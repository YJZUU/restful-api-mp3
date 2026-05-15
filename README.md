# restful-api-mp3
2023 RESTful API 구현 - Spring Boot · MySQL · Swagger-UI

## 🔐 RESTful API 구현
개인 프로젝트 | 2023.03 ~ 07

데이터 흐름과 서버 처리 과정을 이해하기 위해
Spring Boot 기반 REST API를 직접 설계·구현한 프로젝트입니다.

> 본 프로젝트는 수업 과제로 구현하였으며, DB 설계 및 CRUD 구현을 직접 수행하였습니다.

## 🔍 핵심 구현

- Controller → Service → Repository **3계층 구조** 분리로 유지보수성 확보
- **Swagger-UI** 로 API 문서화 및 QA 호출 최소화
- **공통 예외 처리** (ResourceNotFoundException) → JSON 응답 통일, 실패 원인 자동 반환
- POST / GET / PUT / DELETE 전체 흐름 검증 및 DB 반영 확인

## 🛠️ 사용 기술

| 구분 | 내용 |
|------|------|
| 언어 | Java |
| 프레임워크 | Spring Boot |
| DB | MySQL |
| 문서화 | Swagger-UI |
| 빌드 | Maven |

## 📊 구현 흐름

1. **구조 설계** — Controller·Service·Repository 3계층 분리
2. **Entity 정의** — DB 테이블 직접 설계 (mp3 정보 관리)
3. **CRUD 구현** — 요청·응답·DB 반영까지 전체 흐름 구현
4. **품질 안정화** — Swagger-UI 문서화 + 공통 예외 처리

## 📁 파일 구성

    restful-api-mp3/
    ├── application.properties
    ├── pom.xml
    └── java/java/project/
        ├── Application.java
        ├── config/SwaggerConfig.java
        ├── controller/Mp3Controller.java
        ├── exception/ResourceNotFoundException.java
        ├── mode
