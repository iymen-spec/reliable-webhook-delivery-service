# Reliable Webhook Delivery Service

A Spring Boot service that accepts webhook delivery requests, persists them, and processes outbound delivery asynchronously.

## Current Behavior

A client submits a delivery request to the API.

The service:

1. Accepts the request and stores it as `PENDING`.
2. Returns HTTP `202 Accepted` with the generated delivery ID.
3. Periodically polls the database for `PENDING` deliveries.
4. Marks a delivery as `PROCESSING`.
5. Sends one HTTP `POST` request to the configured destination.
6. Marks the delivery as:
   - `SUCCESS` when the destination returns a `2xx` response.
   - `UNSUCCESSFUL` when the destination returns a non-`2xx` response or the outbound connection cannot be established.

The polling currently runs with a fixed delay of 5 seconds.

## Tech Stack

- Java
- Spring Boot
- Spring Web MVC
- Spring Data JPA
- PostgreSQL
- Flyway
- Docker Compose
- Maven

## Prerequisites

To run the project locally, you need:

- Java
- Docker
- Docker Compose

The repository includes the Maven wrapper, so a separate Maven installation is not required.

## Start PostgreSQL

From the project root:

```powershell
docker compose up -d
```

The local PostgreSQL instance uses:

- Database: `webhook_delivery`
- Port: `5433`
- Username: `webhook`
- Password: `webhook_dev_password`

These credentials are intended for local development only.

Flyway automatically applies the database migration when the application starts.

## Run the application

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

The application starts on `http://localhost:8080`.

## API

### Create a delivery

`POST /api/deliveries`

`Content-Type: application/json`

Example request:

```json
{
  "destinationUrl": "https://example.com/webhook",
  "body": "{\"event\":\"example\"}",
  "headers": {
    "X-Example-Header": [
      "example-value"
    ]
  }
}
```

`destinationUrl` is required. `body` and `headers` may be omitted; missing values are normalized to an empty body and empty header map.
The delivery body is forwarded as provided. Outbound headers are also forwarded as provided; if the destination requires a specific Content-Type such as application/json, include that value in the headers map.

### Response

A successfully accepted delivery returns `202 Accepted`. The response body contains the generated delivery ID.

Acceptance does not mean that the webhook has already been delivered. Outbound delivery happens asynchronously after the request has been persisted.

## Delivery states

- `PENDING`: accepted and waiting to be processed.
- `PROCESSING`: claimed for an outbound attempt.
- `SUCCESS`: the outbound destination returned a `2xx` response.
- `UNSUCCESSFUL`: the outbound attempt did not produce a successful `2xx` response.

## Current limitations

This implementation does not yet include several reliability features expected from a complete webhook delivery system:

- Retry policy
- Idempotency handling
- Recovery of deliveries stranded in `PROCESSING`
- Delivery attempt history
- Permanent-failure policy
- Explicit outbound request timeouts
- Header filtering policy
- Production observability
- Automated production-path tests
- CI
- Full application containerization

The current implementation performs one outbound attempt for each discovered `PENDING` delivery.