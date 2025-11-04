
# Getting Production Ready with Monitoring (Java Web App examples)

Two minimal web app examples illustrating  **monitoring**:

1. **spring-boot-manual/** — Spring Boot with a manual `/metrics` endpoint.
2. **spring-boot-micrometer/** — Spring Boot + Actuator + Micrometer Prometheus. Exposes `/hello` and `/actuator/prometheus`.


## How to run (each app folder)

```bash
cd <one-of-the-folders>
docker compose up --build
```
Currently the micrometer example only runs via IntellJ, not docker-compose (bug needs to get fixed)

- App endpoints:
  - Spring Boot (manual): http://localhost:8080/hello and http://localhost:8080/metrics
  - Spring Boot + Micrometer: http://localhost:8081/hello and http://localhost:8081/actuator/prometheus

- Prometheus: http://localhost:9090
- Grafana: http://localhost:3000 (default admin/admin)

## Notes
- Prometheus jobs in each folder are pre-configured to scrape the correct path/port via `prometheus.yml`.
- Ports are distinct across examples to allow running them one at a time without conflicts.
- Dockerfiles use multi-stage builds for small runtime images.
- Java 21 is used across all examples.
