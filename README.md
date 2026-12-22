# Secure API Gateway & Rate Limiting System

A Java-first portfolio project using Java 17, Spring Boot, MySQL, Redis and a browser dashboard.

## Features
- Admin can register API clients and generate unique API keys.
- Raw API keys are returned once; only their SHA-256 hashes are stored.
- API key validation through the `X-API-Key` request header.
- API key revocation.
- Redis fixed-window rate limiting per client.
- Request logs store client ID, endpoint, HTTP method, response status, latency and timestamp.
- Admin dashboard refreshes every five seconds.
- Admin endpoints require `X-Admin-Key`.

## Requirements
Install Java 17+, Maven 3.8+, and Docker Desktop/Engine with Compose.

## Start
Run these commands from the project root:

```bash
docker compose up -d
mvn spring-boot:run
```

Open `http://localhost:8080`. Enter admin key `change-this-admin-key` and click Connect. Click Create client + API key, enter a client name, and copy the returned API key. Paste it into the test area and call either protected endpoint.

## Test with curl
Create a client:

```bash
curl -X POST http://localhost:8080/api/admin/clients -H "Content-Type: application/json" -H "X-Admin-Key: change-this-admin-key" -d "{\"name\":\"Demo Client\"}"
```

Call the protected endpoint with the key returned:

```bash
curl http://localhost:8080/api/public/hello -H "X-API-Key: PASTE_KEY_HERE"
```

Send more than 10 requests within 60 seconds to trigger HTTP 429:

```powershell
1..12 | ForEach-Object { curl.exe -i http://localhost:8080/api/public/hello -H "X-API-Key: PASTE_KEY_HERE" }
```

## API routes

| Method | Route | Access |
|---|---|---|
| POST | `/api/admin/clients` | Admin |
| GET | `/api/admin/clients` | Admin |
| POST | `/api/admin/keys/{keyId}/revoke` | Admin |
| GET | `/api/admin/logs` | Admin |
| GET | `/api/admin/summary` | Admin |
| GET | `/api/public/hello` | API key |
| GET | `/api/public/products` | API key |

Admin routes use `X-Admin-Key`; protected public routes use `X-API-Key`.

## Settings
Edit `src/main/resources/application.properties`:
- `gateway.admin-key`
- `gateway.rate-limit`
- `gateway.rate-window-seconds`
- MySQL and Redis connection details

## Architecture and limitations
Client -> Spring Boot gateway filter -> API key validation (MySQL) -> Redis rate limiter -> protected controller -> MySQL request log -> dashboard.

The rate limiter is a fixed-window counter. It is intentionally simple; bursts can occur at adjacent window boundaries. The dashboard polls every five seconds, so it is near-live rather than streaming. This project protects demo endpoints inside the same Spring Boot app; it does not yet reverse-proxy arbitrary upstream services. Admin access uses a single shared key, not a full user/role identity system. Change the default admin key before publishing and never commit real secrets. This is a learning prototype, not a production security gateway.

Stop containers with `docker compose down`. To delete local database data too, use `docker compose down -v`.
