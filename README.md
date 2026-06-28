# pilot-java-gradle-kts

SCA(BomLens/sbom-tools) 다중 환경 이차 종속성 검출 검증용 fixture.

- **lockfile-less**: 의도적으로 lockfile 을 두지 않는다. BomLens 의 build-prep 가 lockfile 없는 소스에서 이차 종속성을 복원하는지 검증하기 위함이다.
- 직접 의존성만 선언하며, 스캔 시 추이(transitive) 의존성까지 펼쳐지는지 본다.
