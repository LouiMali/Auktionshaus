# Architektur Auktionshaus

Stand nach der Planung. Klassen, die neu dazukommen, sind mit *neu* markiert. Wird mit 06B am Code nachgeführt.

## Schichten

| Schicht | Backend | Frontend |
|---|---|---|
| Oberfläche | | `pages/*`, `components/*`, `AuthProvider` *neu*, `RequireRole` *neu*, `RegisterPage` *neu*, `ProfilePage` *neu* |
| Zugriff auf die API | `controller/*`, `AuthController` *neu*, `SecurityConfig` *neu* | `api.js` mit `apiFetch` und Bearer-Token |
| Logik | `service/*`, `AppUserService` *neu*, `TokenService` *neu* | `validateBid.js`, `validateItem.js` |
| Daten | `model/*`, `repository/*`, `AppUser` *neu*, `Bid` *neu*, `Role` *neu* | |
| Datenbank | PostgreSQL 18 im Container `auktionshaus-postgres`, Port 5433 | |

## Entities

| Entity | Wichtige Felder | Beziehungen |
|---|---|---|
| `AppUser` *neu* | `username` (unique), `password` (BCrypt), `role`, `faction`, `gold` | hat viele `Auction` als Verkäufer, viele `Bid` |
| `Item` | `name`, `rarity` | gehört zu einer `Category` |
| `Category` | `name` | hat viele `Item` |
| `Auction` | `startPrice`, `currentBid`, `bidCount`, `endsAt`, `version` *neu* | gehört einem `Item` und einem Verkäufer `AppUser` *neu*, hat viele `Bid` |
| `Bid` *neu* | `amount`, `createdAt` | gehört einer `Auction` und einem Bieter `AppUser` |
