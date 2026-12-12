# Sicherheitskonzept Auktionshaus

Stand nach der Planung. Wird mit 06B am Code nachgeführt.

## Rollen und Rechte

Siehe `permissions.md`. Kurz: `PLAYER` bietet, versteigert und sieht eigene Daten. `ADMIN` darf zusätzlich den Katalog ändern.

## Passwörter

- Gespeichert als BCrypt-Hash in `app_users.password_hash`, nie im Klartext.
- Das Passwort der Testbenutzer steht nur in `backend/secrets.properties` und `backend/bruno/.env`, beide in `.gitignore`.
- Das Login im Klartext aus dem Startpunkt (`LoginPage.jsx`) wird entfernt.

## Token

- Nach dem Login gibt `/api/auth/login` ein JWT zurück, signiert vom `TokenService`. Darin stehen Benutzername und Rolle, kein Passwort.
- Das Frontend legt es im `sessionStorage` ab und schickt es als `Authorization: Bearer ...`. Bei 401 meldet es ab.
- Das Backend prüft jedes Token als Resource Server. Der Benutzer kommt aus dem Token, nie aus der Adresse.

## Bedrohungen und Gegenmassnahmen

| Bedrohung | Gegenmassnahme |
|---|---|
| Jemand liest Passwörter aus der Datenbank | BCrypt-Hash |
| Ein Passwort landet auf GitHub | `secrets.properties` und Bruno-`.env` in `.gitignore` |
| Ein PLAYER ändert den Katalog | Regel in der `SecurityFilterChain`: nur `ADMIN` für `POST`, `PUT`, `DELETE /api/items/**` → 403 |
| Jemand zieht eine fremde Auktion zurück oder bietet im Namen eines anderen | Benutzer aus dem Token, Besitz im Service prüfen → 403 |
| Zwei Gebote überschreiben sich | `@Version` an `Auction` → 409 |
| Gold wird negativ | atomares `UPDATE` und `CHECK (gold >= 0)` |
| Gefälschtes oder abgelaufenes Token | Signatur und Ablauf prüfen → 401 |
