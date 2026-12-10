# Auktionshaus für mehrere Benutzer

Ein Auktionshaus für Items aus einem Fantasy-Katalog, als Startpunkt für das Gruppenprojekt in Modul 223. Ein Repository mit zwei Teilen:

| Ordner | Was | Öffnen mit |
|---|---|---|
| `backend` | Spring Boot 4.1 mit Java 25, PostgreSQL, Swagger UI | IntelliJ IDEA |
| `frontend` | React mit Vite | VS Code |

`docker-compose.yml` im Hauptordner startet die Datenbank.

## Starten

1. Docker Desktop läuft. Im Hauptordner startet `docker compose up -d` den Container `auktionshaus-postgres` auf Port 5433. So läuft er neben `m223-postgres` aus der Quiz-App.
2. `backend` in IntelliJ öffnen und `AuktionshausBackendApplication` starten. Die API läuft auf http://localhost:8080/api, Swagger UI auf http://localhost:8080/swagger-ui.html. In einer leeren Datenbank legt der `DataSeeder` 4 Kategorien, 8 Items und 3 laufende Auktionen an.
3. Im Ordner `frontend` einmal `npm install`, dann `npm run dev`. Die App läuft auf http://localhost:5173.

## Was der Startpunkt kann

- **Markt:** alle Auktionen mit Restzeit, offene zuerst, beendete darunter.
- **Auktion:** Details und Bieten. Jedes Gebot liegt mindestens 5 Prozent über dem letzten, das erste mindestens beim Startpreis.
- **Katalog:** Items erfassen, ändern, löschen und versteigern, nach dem Login.

Was noch fehlt, ist Absicht: Es gibt keine Benutzer, kein Gold, und das Login steht im Frontend im Klartext. Wer bietet, bleibt unbekannt, und zwei gleichzeitige Gebote überschreiben sich. Daraus wird in den Blöcken 01B bis 06B eine App für mehrere Benutzer, siehe `docs/aufgaben.md`.

## Prüfen

- Backend: `./mvnw test` im Ordner `backend`, Docker muss laufen.
- Frontend: `npm test` und `npm run lint` im Ordner `frontend`.
- Anfragen von Hand: die Sammlung im Ordner `backend/bruno` mit Bruno öffnen.
# Auktionshaus
