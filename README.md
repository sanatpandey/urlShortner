# URL Shortener (Kotlin + Spring Boot 3.5)

## Run locally
```bash
docker-compose up -d postgres redis
./gradlew bootRun
```

### API
- POST `/api/v1/urls?url=https://example.com` → `{ shortCode, shortUrl }`
- GET `/{code}` → 302 redirect

Swagger UI: `/swagger`


## New Features
- **Custom Alias**: Provide `alias` in POST body to set your own short code.
- **Expiry**: Provide `ttlSeconds` in POST body to auto-expire link.

### Example
```bash
curl -X POST http://localhost:8080/api/v1/urls   -H "Content-Type: application/json"   -d '{"url":"https://example.com", "alias":"myalias", "ttlSeconds":3600}'
```
