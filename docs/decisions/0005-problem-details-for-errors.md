# 0005 — Problem Details for error responses

Date: 2026-12-14

## Context
Without a common format, each kind of error looks different: Spring returns an HTML
"Whitelabel Error Page" to browsers, a JSON with `timestamp` and `error` to other clients, and
validation errors do not say which fields failed. Clients would need special handling for each case.

## Decision
- All errors use the Problem Details format (RFC 9457), through Spring's `ProblemDetail`.
- A single `@RestControllerAdvice` (`GlobalExceptionHandler`) translates exceptions into HTTP
  responses. It extends `ResponseEntityExceptionHandler`, so Spring MVC's own errors
  (unknown routes, unsupported methods, malformed JSON) use the same format.
- Services throw exceptions that describe what happened, without knowing about HTTP:

| Exception | Meaning | Status |
| --- | --- | --- |
| `ResourceNotFoundException` | The requested resource does not exist | 404 |
| `ConflictException` | The operation conflicts with the current state | 409 |
| `MethodArgumentNotValidException` (Spring) | Request body fails `@Valid` | 400 |

- Validation errors add an `errors` property with each invalid field and its message.

## Consequences
- Clients handle every error the same way, with `status`, `title` and `detail`, and know
  exactly which fields to fix when validation fails.
- Controllers and services contain no error-handling code: no `try/catch`, no status codes.
- The mapping between exceptions and status codes lives in one place, so it can change
  without touching the rest of the code.
- Any foreseeable error must have its own exception; otherwise it ends up as a 500.
- Error messages must not expose internal details such as SQL or stack traces.