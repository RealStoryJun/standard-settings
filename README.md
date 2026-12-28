# 표준 설정

전자잉크 리더기의 기본 홈 화면에서 찾기 어려운 Android 설정을 큰 흑백 버튼으로 엽니다. 독립 실행 앱으로 키보드를 함께 설치할 필요가 없습니다.

**[최신 APK 다운로드](https://github.com/RealStoryJun/standard-settings/releases/latest/download/StandardSettings.apk)** · [버전별 파일과 SHA-256](https://github.com/RealStoryJun/standard-settings/releases) · [소스 코드](source/src/) · [소스 ZIP](https://github.com/RealStoryJun/standard-settings/archive/refs/tags/v1.6.zip)

Android 9 이상이며 외부 APK 설치가 가능한 기기에서 사용합니다. 별도의 루트 권한이나 USB 디버깅이 필요하지 않습니다.

## 사용하기

APK를 설치한 뒤 **표준 설정**을 열고 원하는 항목을 누릅니다. 시스템 설정을 직접 바꾸는 작업은 열린 Android 화면에서 사용자가 선택합니다. 뒤로 가기를 누르면 목록으로 돌아옵니다.

| 메뉴 | 예시 |
|---|---|
| Android 전체 설정 | 기기의 기본 Android 설정 화면 |
| 키보드와 언어 | 입력기 선택, 키보드 관리, 언어 |
| 앱과 권한 | 앱 목록, 기본 앱, 알림 접근 |
| 연결 | Wi-Fi, 블루투스, VPN |
| 화면과 기기 | 글자 크기, 디스플레이, 저장 공간 |
| 개인정보와 시스템 | 개인정보, 보안, 날짜와 시간, 태블릿 정보 |

기기에 없는 메뉴나 접근이 제한된 항목에는 **지원 안 됨**이 표시됩니다. 시스템에서 공개한 화면만 실행하며 제조사 제한을 우회하지 않습니다. 앱은 인터넷 권한을 요청하지 않습니다.

## 화면과 개발

세로는 두 열로 배치합니다. 충분히 넓은 가로 창에서는 두 열씩 두 구역을 표시합니다. 글자가 커지면 제목을 줄바꿈하고 목록을 스크롤합니다. 흰 배경에 검은 테두리와 굵은 글씨를 사용하며 버튼을 누르면 흑백이 반전됩니다.

[빌드와 검증](docs/BUILD.md) · [메뉴 코드](source/src/Home.java) · [MIT 라이선스](LICENSE)

이 앱은 독립 제작한 설정 바로가기입니다. Android 시스템 설정 앱을 교체하지 않습니다.
