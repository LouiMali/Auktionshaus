# Testspezifikation Auktionshaus

Auktionshaus für mehrere Benutzer, Stand nach der Planung. Die Spalte Story nennt die Nummer aus den Issues auf GitHub. Test und Ist füllen wir im Projekt aus.

## Wie wir testen

- Backend mit `.\mvnw test` im Ordner `backend`, Docker muss laufen. Frontend mit `npm test` im Ordner `frontend`. Von Hand mit Bruno, die Sammlung im Ordner `backend/bruno`.
- Testbenutzer: `admin` mit der Rolle `ADMIN`, `mira` (Fraktion `sonnenwacht`) und `brom` (Fraktion `aschenfaust`) mit der Rolle `PLAYER`. Das Passwort steht nur in `backend/secrets.properties` und `backend/bruno/.env`, nicht hier.
- Ein Test legt nur eigene Daten an: einen eigenen Benutzer mit eigenem Namen, ein eigenes Item und eine eigene Auktion. Am Schluss löscht er sie wieder, damit die Daten der Testbenutzer gleich bleiben.
- Gleichzeitige Fälle (F4, N1) prüfen wir mit zwei Browserfenstern oder zwei Bruno-Anfragen mit derselben Version.

## Funktionale und Multi-User-Fälle

| Nr | Story | Fall | Wer | Soll | Test | Ist |
|---|---|---|---|---|---|---|
| F1 | 3 | Gebot ab Mindestgebot mit genug Gold | mira, PLAYER | 200, Gold von mira sinkt um den Betrag, Gebot steht in `bids` | | |
| F2 | 3 | brom überbietet mira | brom, PLAYER; mira, PLAYER | 200 für brom, mira hat wieder so viel Gold wie vor ihrem Gebot | | |
| F3 | 3 | Gebot mit zu wenig Gold | mira, PLAYER | 400, Gold, Gebote und Auktion unverändert (Rollback) | | |
| F4 | 3 | Zwei bieten gleichzeitig mit derselben Version | mira und brom, PLAYER | eines 200, das andere 409 mit „Jemand war schneller“, Gold des zweiten unverändert | | |
| F5 | 8 | Eigene Auktionen abrufen | mira, PLAYER | 200, nur Auktionen mit Verkäuferin mira | | |
| F6 | 8 | Eigene Auktion ohne Gebote zurückziehen | mira, PLAYER | 204, Auktion nicht mehr im Markt | | |
| F6b | 8 | Eigene Auktion mit Geboten zurückziehen | mira, PLAYER | 409, Auktion und Gebote bleiben | | |
| F7 | 8 | Fremde Auktion zurückziehen | brom, PLAYER | 403, die Auktion von mira bleibt im Markt | | |
| F8 | 8 | Auf die eigene Auktion bieten | mira, PLAYER | 400, kein Gebot gespeichert | | |
| F9 | 6 | Item erfassen | admin, ADMIN | 201, Item im Katalog | | |
| F10 | 6 | Item erfassen ohne Recht | mira, PLAYER | 403, Katalog unverändert, Knöpfe in der Oberfläche nicht sichtbar | | |
| F11 | 6 | Item ändern ohne Token | niemand angemeldet | 401, Item unverändert | | |
| F12 | 6 | Item löschen, das in einer laufenden Auktion steckt | admin, ADMIN | 409, Item bleibt | | |

## Nichtfunktionale Fälle

| Nr | Fall | Ziel | Test | Ist |
|---|---|---|---|---|
| N1 | 20 Personen bieten im selben Moment auf dieselbe Auktion | 0 Antworten mit 500, genau ein Gebot pro Version angenommen, Summe des Golds aller Personen vor und nach dem Test gleich | | |

### Protokoll N1

| Datum | Personen | Angenommen | 409 | 500 | Gold-Summe gleich |
|---|---|---|---|---|---|
| | | | | | |

## Prüfung der fünf Aspekte aus 05B

| Aspekt | Fälle |
|---|---|
| Jede Rolle hat einen Fall | PLAYER: F1–F8, ADMIN: F9, F12 |
| Fremde Daten | F7 |
| Zwei im selben Moment | F4, N1 |
| Eine alte Version | F4 |
| Welche Daten ein Test anlegt und löscht | „Wie wir testen“ |
