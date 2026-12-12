# Transaktionen im Auktionshaus

Stand nach der Planung. Wird mit 04A und 06A am Code nachgeführt.

## Bieten: `AuctionService.placeBid`

Eine Methode mit `@Transactional`. Der Bieter kommt aus dem Token.

| Schritt | Was passiert | Wenn es schiefgeht |
|---|---|---|
| 1 | Auktion laden, prüfen: offen, nicht die eigene, Betrag ≥ Mindestgebot, Version gleich | 404, 400 oder 409, noch nichts geändert |
| 2 | Gold des Bieters atomar senken: `UPDATE app_users SET gold = gold - :betrag WHERE id = :id` | `gold >= 0` verletzt → 400 „Zu wenig Gold“, Rollback |
| 3 | Dem bisher Höchstbietenden sein Gold zurückgeben | Rollback von Schritt 2 |
| 4 | Gebot als neue Zeile in `bids` speichern | Rollback von 2 und 3 |
| 5 | Höchstgebot, Anzahl Gebote und Höchstbietenden an der Auktion ändern, `@Version` steigt | `OptimisticLockException` → 409, Rollback von 2 bis 4 |

Alles oder nichts: Nach einem Fehler hat jede Person genau so viel Gold wie vorher.

## Auktion abschliessen

Ebenfalls `@Transactional`, ausgelöst beim ersten Laden nach dem Ende oder durch einen `@Scheduled`-Job.

1. Auktion als abgeschlossen markieren (nur einmal, dank `@Version`)
2. Item an den Gewinner
3. Höchstgebot als Gold an den Verkäufer

Ohne Gebot geht das Item an den Verkäufer zurück.

## Was die Datenbank selbst schützt

- `CHECK (gold >= 0)` auf `app_users`
- `UNIQUE (username)` auf `app_users`
- Fremdschlüssel von `bids` auf `auctions` und `app_users`
