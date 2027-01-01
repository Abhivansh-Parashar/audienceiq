# API contract
Base URL: http://localhost:8080/api/v1
All dates in UTC. Dates in analytics requests are inclusive, from <= to, at most 91 calendar days.

## GET /analytics/summary?from=2026-12-01&to=2026-12-14
Returns from, to, totalEvents, uniqueViewers and watchSeconds. totalEvents counts accepted viewing records; uniqueViewers counts distinct viewer IDs globally in the window, independent of platform; watchSeconds is the sum of duration values. Empty ranges return zero counts.

## GET /analytics/daily?from=2026-12-01&to=2026-12-14
Array of {date,totalEvents,watchSeconds} in ascending date order; includes zero-event days.
## GET /events?page=0&size=20
Paginated list sorted descending by viewedAt and id, size 1–100.
## POST /events
Example body:
```json
{"sourceEventId":"manual-001","viewerId":"viewer-1001","contentTitle":"Morning Brief","platform":"STREAMING","region":"North","viewedAt":"2026-12-12T16:30:00Z","watchSeconds":300}
```
Accepted platforms: TELEVISION, STREAMING, MOBILE. An invalid body returns HTTP 400. An accepted request returns HTTP 201 and the persisted event.
## GET /actuator/health
Application health at root, outside /api/v1.
