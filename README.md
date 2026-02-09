# Health Service (Spring Boot)

Folder structure:

- health-service/
  - pom.xml
  - src/
    - main/
      - java/com/example/health/HealthApplication.java
      - java/com/example/health/HealthController.java
      - resources/application.properties

Commands:

- Build package:

```bash
mvn -f health-service/pom.xml clean package
```

- Run with Maven:

```bash
mvn -f health-service/pom.xml spring-boot:run
```

- Run packaged jar (after build):

```bash
java -jar health-service/target/health-service-0.0.1-SNAPSHOT.jar
```

Health endpoint:

- GET /health -> returns JSON {"status":"ok"}
