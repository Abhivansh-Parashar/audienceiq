# Architecture
AudienceIQ is a modular monolith, not a microservice system. The React dashboard reads the same API used for event ingestion and reporting. Each request is processed by a controller, then a service, then JPA repositories. PostgreSQL is the Compose database; H2 is for simple local development.
- event module — ingest and list audience events, validation and persistence
- analytics module — summary and chronological daily metrics, inclusive UTC date windows
- common — HTTP error responses
- config — deterministic synthetic seed data
- Redis is available in Compose for a later caching ticket; the current application does not connect to it.
- No authentication is present; the local API accepts synthetic data only and is not suitable for public deployment.
- Schema uses Hibernate update in development only. A production migration strategy is outside the initial baseline.
- A source event ID identifies an externally generated viewing event. A viewer may have viewing events across multiple platforms. See API contract for expected reporting semantics.
- No third-party services, paid API keys or personal data are required.
