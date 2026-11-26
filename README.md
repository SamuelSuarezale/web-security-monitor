# Web Security Monitor

REST API that monitors the security posture of small business websites: SSL certificate expiry, HTTP security headers, and SPF/DMARC email records. Each scan is stored with a score and fix recommendations.

> **Status:** work in progress. Built as a hands-on project to learn Java, Spring Boot, PostgreSQL, Docker and Kubernetes.

## Stack

- Java 25, Spring Boot 4, Spring Data JPA, Maven
- PostgreSQL 17 (Docker)

## Roadmap

- [x] Project setup and PostgreSQL connection
- [x] `Site` entity (domain to monitor, verification token)
- [ ] Domain ownership verification via DNS TXT record
- [ ] Security checks: TLS, headers, SPF/DMARC
- [ ] Scan history with scoring
- [ ] Authentication (JWT / API keys)
- [ ] Async scans with workers and a message queue
- [ ] Docker Compose and Kubernetes manifests

## Run locally

Requirements: JDK 25 and Docker.

```bash
docker run -d --name pg-monitor \
  -e POSTGRES_USER=monitor \
  -e POSTGRES_PASSWORD=change_me \
  -e POSTGRES_DB=monitor_db \
  -p 5433:5432 \
  -v pgdata-monitor:/var/lib/postgresql/data \
  postgres:17

export DB_PASSWORD=change_me
./mvnw spring-boot:run
```

The database password is read from the `DB_PASSWORD` environment variable and is never stored in the code.