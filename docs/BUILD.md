# 마스터 링크 빌드와 검증

[첫 화면](../README.md) · [앱 선언](../source/AndroidManifest.xml) · [빌드 스크립트](../tools/Build-Unsigned.ps1)

Windows PowerShell 7 환경에서 JDK 17, Android SDK Platform 35, Android SDK Build-Tools를 준비합니다. JDK와 SDK의 위치를 각각 `JAVA_HOME`과 `ANDROID_SDK_ROOT`에 지정합니다. 다른 프로젝트나 추가 라이브러리는 필요하지 않습니다.

```powershell
.\tools\Build-Unsigned.ps1 -ToolsRoot $env:ANDROID_SDK_ROOT
```

새 작업 폴더의 `MasterLink-unsigned.apk`가 출력됩니다. 직접 빌드한 APK를 설치하려면 본인의 테스트 키로 서명해야 합니다. 설치된 공식 배포본을 다른 키로 서명한 파일로 덮어쓸 수 없습니다. 기존 앱과 데이터를 유지하려면 [릴리스](https://github.com/RealStoryJun/standard-settings/releases)의 서명된 파일을 사용하세요.

## 다운로드 파일 확인

1.7의 `MasterLink.apk`와 `SHA256SUMS.txt`를 같은 폴더에 저장하고 PowerShell에서 아래 명령을 실행합니다. 이전 다운로드 링크를 위해 1.7에도 같은 설치 파일을 `StandardSettings.apk`라는 이름으로 함께 제공합니다. 두 파일의 SHA-256은 같습니다.

```powershell
$expected = ((Get-Content .\SHA256SUMS.txt -First 1) -split '\s+')[0]
if ((Get-FileHash .\MasterLink.apk -Algorithm SHA256).Hash -ne $expected) { throw 'SHA-256 mismatch' }
```

[Home.java](../source/src/Home.java)의 메뉴 37개는 기기의 설정 화면 지원 여부에 따라 활성화됩니다. 변경 후 세로 두 열, 넓은 가로 네 열, 글자 확대, 미지원 항목 줄바꿈과 시스템 설정에서 돌아오는 동작을 확인하세요.

소스와 배포 APK의 실행 코드 및 리소스 대조에는 같은 버전의 도구를 사용합니다. 이 릴리스는 JDK 17과 D8 8.6.2-dev로 빌드했습니다. SDK와 빌드 도구 버전에 따라 바이너리 결과가 달라질 수 있습니다.
