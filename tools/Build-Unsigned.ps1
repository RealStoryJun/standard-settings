#requires -Version 7.0
# Build a working copy without accessing either the release APK or any signing key.
[CmdletBinding()]
param(
    [Parameter(Mandatory)][string]$ToolsRoot,
    [string]$JdkHome,
    [string]$SourceDir=(Join-Path $PSScriptRoot '../source'),
    [string]$WorkDir
)
$ErrorActionPreference='Stop'
$ToolsRoot=(Resolve-Path -LiteralPath $ToolsRoot).Path
$SourceDir=(Resolve-Path -LiteralPath $SourceDir).Path
if(!$JdkHome){$JdkHome=(Get-ChildItem -LiteralPath $ToolsRoot -Directory -Filter 'jdk-17*'|Select-Object -First 1).FullName}
if(!$JdkHome){$JdkHome=$env:JAVA_HOME}
if(!$JdkHome){throw 'Specify JDK 17 with -JdkHome.'}
$java=Join-Path (Resolve-Path -LiteralPath $JdkHome).Path bin
$bt=Join-Path $ToolsRoot android-15
if(!(Test-Path -LiteralPath "$bt/aapt.exe")){
    $bt=(Get-ChildItem -LiteralPath "$ToolsRoot/build-tools" -Directory|Where-Object {Test-Path -LiteralPath (Join-Path $_.FullName 'aapt.exe')}|Sort-Object Name -Descending|Select-Object -First 1).FullName
}
$jar=Join-Path $ToolsRoot android-35/android.jar
if(!(Test-Path -LiteralPath $jar)){$jar=Join-Path $ToolsRoot platforms/android-35/android.jar}
if(!$WorkDir){$WorkDir=Join-Path ([IO.Path]::GetTempPath()) ('StandardSettings-'+[guid]::NewGuid().ToString('N'))}
if(Test-Path -LiteralPath $WorkDir){throw 'Choose a new work directory.'}
[xml]$manifest=Get-Content -LiteralPath "$SourceDir/AndroidManifest.xml" -Raw
if($manifest.manifest.package -ne 'local.ink.settings'){throw 'Wrong source project.'}
$api=$manifest.manifest.'uses-sdk'.GetAttribute('minSdkVersion','http://schemas.android.com/apk/res/android')
function Assert-BuildStep { if($LASTEXITCODE -ne 0){throw "Build failed: exit $LASTEXITCODE"} }
$out=(New-Item -ItemType Directory -Path $WorkDir).FullName
Push-Location -LiteralPath $out
try{
    Copy-Item -LiteralPath "$SourceDir/AndroidManifest.xml","$SourceDir/res","$SourceDir/src" -Destination . -Recurse
    New-Item -ItemType Directory -Path build/classes |Out-Null
    $aapt=@('package','-f','-M','AndroidManifest.xml','-S','res','-I',$jar,'-F','build/raw.apk','-m','-J','build')
    New-Item -ItemType Directory -Path assets|Out-Null
    Copy-Item -LiteralPath "$SourceDir/assets/LICENSE.txt" -Destination assets
    $aapt+=@('-A','assets')
    & "$bt/aapt.exe" @aapt
    Assert-BuildStep
    $files=@(Get-ChildItem -LiteralPath src -Recurse -File -Filter '*.java'|ForEach-Object {$_.FullName})
    & "$java/javac.exe" -encoding UTF-8 --release 8 -cp $jar -d build/classes @files
    Assert-BuildStep
    & "$java/jar.exe" cf build/app.jar -C build/classes .
    Assert-BuildStep
    & "$java/java.exe" -cp "$bt/lib/d8.jar" com.android.tools.r8.D8 --min-api $api --lib $jar --output build build/app.jar
    Assert-BuildStep
    Push-Location build
    try{
        $dex=@(Get-ChildItem -File -Filter 'classes*.dex'|ForEach-Object {$_.Name})
        & "$bt/aapt.exe" add raw.apk @dex
        Assert-BuildStep
    }finally{Pop-Location}
    & "$bt/zipalign.exe" -f 4 build/raw.apk StandardSettings-unsigned.apk
    Assert-BuildStep
    "Unsigned APK: $out/StandardSettings-unsigned.apk"
}finally{Pop-Location}
