# Rechte im Auktionshaus

Stand nach der Planung. Wird mit 02B, 04A und 05A am Code nachgeführt. Die Adressen für Gebote, `mine` und Zurückziehen sind geplant und werden beim Bauen bestätigt.

| Anfrage | Ohne Token | PLAYER | ADMIN |
|---|---|---|---|
| `POST /api/auth/register`, `POST /api/auth/login` | 200/201 | 200 | 200 |
| `GET /api/items/**`, `GET /api/categories` | 401 | 200 | 200 |
| `POST`, `PUT`, `DELETE /api/items/**` | 401 | 403 | 201/200/204, 409 wenn in Auktion |
| `GET /api/auctions`, `GET /api/auctions/{id}` | 401 | 200 | 200 |
| `POST /api/auctions` (versteigern) | 401 | 201, Verkäufer aus dem Token | 201 |
| `POST /api/auctions/{id}/bids` (bieten) | 401 | 200; 400 bei eigener Auktion oder zu wenig Gold; 409 bei alter Version | wie PLAYER |
| `DELETE /api/auctions/{id}` (zurückziehen) | 401 | 204 eigene ohne Gebote; 403 fremde; 409 mit Geboten | wie PLAYER |
| `GET /api/auctions/mine`, `GET /api/bids/mine` | 401 | 200, nur eigene | 200, nur eigene |
| `GET /api/users/me` (Profil mit Gold) | 401 | 200 | 200 |

Fehler kommen als 400, 401, 403, 404 oder 409, nie als 500.
