# 마스터 링크 1.7

전자잉크 리더기에서 키보드를 바꾸거나 글자 크기를 조절할 때, 제조사 홈 화면에서 찾기 어려운 Android 설정으로 바로 이동합니다. 큰 흑백 버튼에 굵은 테두리를 두르고, 누르는 동안 검정과 흰색을 반전해 선택한 항목을 표시합니다.

**[1.7 APK 다운로드](https://github.com/RealStoryJun/standard-settings/releases/download/v1.7/MasterLink.apk)** · **[사진으로 보는 사용 설명서](docs/MANUAL.md)** · [버전별 파일과 SHA-256](https://github.com/RealStoryJun/standard-settings/releases)

1.7부터 **표준 설정**의 이름이 **마스터 링크**로 바뀌었습니다. 기존 앱을 지우지 않고 `MasterLink.apk`로 업데이트할 수 있습니다.

Android 9 이상에서 외부 APK 설치를 허용하는 기기라면 마스터 링크만 설치해 쓸 수 있습니다. 루트 권한, USB 디버깅, 인터넷 권한은 필요하지 않습니다.

<p align="center">
  <a href="docs/images/23-settings-port.png"><img src="docs/images/23-settings-port.png" width="34%" alt="세로 화면의 두 열 메뉴와 상단 Android 전체 설정 버튼"></a>
  <a href="docs/images/22-settings-land.png"><img src="docs/images/22-settings-land.png" width="60.44%" alt="가로 화면의 두 구역에 나란히 나타난 다섯 가지 설정 분류"></a>
</p>

*빅미 B1051C에서 마스터 링크 1.7을 열었습니다. 세로에서는 메뉴가 두 열로 이어지고, 가로에서는 다섯 분류가 좌우 두 구역에 나뉩니다. 사진을 누르면 원본을 볼 수 있습니다.*

## 처음 사용하기

1. **MasterLink.apk**를 설치하고 앱 목록에서 **마스터 링크**를 엽니다.
2. 원하는 항목을 누릅니다. 기본 설정 화면 전체를 보려면 위쪽 검은색 **Android 전체 설정**을 누릅니다.
3. 열린 시스템 화면에서 원하는 값을 직접 선택합니다. **뒤로**를 눌러 목록으로 돌아옵니다.

| 하려는 일 | 누를 버튼 |
|---|---|
| 새로 설치한 키보드 사용 | **키보드 관리**에서 허용한 뒤 **입력기 선택**에서 지정 |
| 기본 앱 확인 | **앱과 권한** → **기본 앱** |
| 블루투스 기기 연결 | **연결** → **블루투스** |
| 화면 글씨 키우기 | **화면과 기기** → **글자 및 화면 크기** |
| 기기 모델과 Android 버전 확인 | **개인정보와 시스템** → **태블릿 정보** |

**지원 안 됨** 표시는 해당 기기에서 바로 열 수 없는 항목입니다. 제조사나 펌웨어에 따라 제공되는 화면이 다릅니다. [전체 메뉴와 문제 해결 방법](docs/MANUAL.md#지원-안-됨이-나타날-때)을 확인할 수 있습니다.

## 개발과 라이선스

[소스 코드](source/src/) · [1.7 소스 ZIP](https://github.com/RealStoryJun/standard-settings/releases/download/v1.7/MasterLink-1.7-source.zip) · [빌드와 검증](docs/BUILD.md) · [메뉴 코드](source/src/Home.java) · [MIT 라이선스](LICENSE)

독립 제작한 설정 바로가기 앱입니다. 기존 Android 설정을 그대로 사용하며 시스템이 허용한 화면만 엽니다.
