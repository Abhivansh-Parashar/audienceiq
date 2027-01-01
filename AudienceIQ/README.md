# AudienceIQ

An original, simulated media analytics platform for engineering onboarding. No production or Nielsen data is used. The codebase is intentionally a work in progress.

## Start here
Read [your onboarding ticket](docs/tickets/AQ-101.md). The remaining tickets are in [the backlog](docs/BACKLOG.md). Do not attempt them ahead of assignment.

## Quick start (Windows, macOS, Linux)

**Option A — Docker Desktop:** start Docker, open a terminal in this folder and run:
```bash
docker compose up --build -d
docker compose ps
docker compose logs -f backend
```
Open http://localhost:3000. API via http://localhost:8080. Stop with `docker compose down`; database data is retained. Avoid `down -v` unless you intentionally want to delete the practice database.

**Option B — local development (no Docker):** JDK 21, Maven 3.9+, Node 22+ and npm. In separate terminals:
```bash
cd backend
mvn spring-boot:run
```
```bash
cd frontend
npm ci
npm run dev
```
Open http://localhost:5173. The backend defaults to a persistent H2 database under backend/data; the Compose profile uses PostgreSQL. Redis starts in Compose but is not yet used by the app. The frontend proxies API requests.

Seed data uses the fixed window **December 1–14, 2026** and is generated on an empty database. The dashboard defaults to this range.

## Smoke checks
PowerShell:
```powershell
Invoke-RestMethod http://localhost:8080/actuator/health
Invoke-RestMethod 'http://localhost:8080/api/v1/analytics/summary?from=2026-12-01&to=2026-12-14'
Invoke-RestMethod 'http://localhost:8080/api/v1/events?page=0&size=5'
```
Other shells can use curl for these URLs.

## Tests and builds
```bash
cd backend
mvn clean verify
```
```bash
cd frontend
npm ci
npm run build
```
The starter suite establishes a baseline; it does not cover all known edge cases. Dependencies are resolved on first build. The frontend dependency lockfile is included for reproducible installs.

## Repo layout
- backend: Spring Boot REST API, JPA entities and repositories, service layer, validation, tests
- frontend: React/TypeScript dashboard, API client and reports
- docs: onboarding, architecture, API contract and tickets
- .github: CI and PR template
- compose.yaml: local PostgreSQL, Redis, backend and frontend

## Your own GitHub repository
Extract the ZIP, then initialize Git from this folder, commit the starter, and push to a **new private repository** you own. Create each ticket's branch from main. Keep your original starter commit intact.
```bash
git init -b main
git add .
git commit -m "chore: import AudienceIQ starter"
git switch -c chore/AQ-101-onboarding
```
Create your remote on GitHub and use its displayed commands to push main, then your feature branch. Do not use real customer data or secrets. This project is a local training simulation, not production-ready.

## Documentation
- [Architecture](docs/ARCHITECTURE.md)
- [API contract](docs/API.md)
- [Contribution workflow](CONTRIBUTING.md)
