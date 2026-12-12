# Projekt: Auktionshaus

## Idee

Ein Auktionshaus für Items aus einem Fantasy-Katalog. Jede Person registriert sich, wählt eine Fraktion (`sonnenwacht` oder `aschenfaust`) und bekommt 1000 Gold. Mit dem Gold bietet sie auf Auktionen anderer Personen oder versteigert selbst ein Item aus dem Katalog. Wer überboten wird, bekommt sein Gold zurück. Ist eine Auktion vorbei, bekommt der Gewinner das Item und der Verkäufer das Gold. Den Katalog pflegt ein Admin.

## Rollen

| Rolle | Wer | Darf | Darf nicht |
|---|---|---|---|
| `PLAYER` | jede Person nach der Registrierung, z. B. `mira` und `brom` | Auktionen ansehen, auf fremde Auktionen bieten, Items versteigern, eigene Auktionen ohne Gebote zurückziehen, eigene Auktionen, Gebote und das eigene Gold ansehen | den Katalog ändern, auf eigene Auktionen bieten, fremde Auktionen zurückziehen, das Gold anderer ändern |
| `ADMIN` | `admin`, vom `DataSeeder` angelegt | alles, was `PLAYER` darf, dazu Items im Katalog erfassen, ändern und löschen | Gold von Hand ändern, Gebote anderer löschen, ein Item löschen, das in einer Auktion steckt |

## Was gehört wem

- Jede **Auktion** gehört ihrem Verkäufer (`seller`). Nur er darf sie zurückziehen, und nur solange niemand geboten hat (sonst 409).
- Jedes **Gebot** gehört seinem Bieter (`bidder`). Es wird nie geändert oder gelöscht.
- Das **Gold** gehört der Person. Es ändert sich nur durch Bieten, Überbotenwerden und den Abschluss einer Auktion.
- Der Benutzer kommt immer aus dem Token, nie aus der Adresse oder dem Body.
- Der **Katalog** (Items, Kategorien) gehört niemandem, ihn ändert nur `ADMIN`.

## Wenn zwei gleichzeitig schreiben

- Zwei Personen bieten im selben Moment auf dieselbe Auktion. Beide haben dieselbe Version der Auktion geladen. Das erste Gebot gewinnt, das zweite bekommt **409** und in der Oberfläche „Jemand war schneller“. Dafür hat `Auction` ein Feld mit `@Version`, das Frontend schickt die Version mit.
- Eine Person bietet auf zwei Auktionen gleichzeitig. Das Gold wird in der Datenbank atomar abgezogen, und der Constraint `gold >= 0` verhindert, dass es unter null fällt.

## Was zusammengehört

**Bieten** (`AuctionService.placeBid`, eine `@Transactional`):

1. Gold des Bieters um den Betrag senken
2. dem bisher Höchstbietenden sein Gold zurückgeben
3. das Gebot als neue Zeile in `bids` speichern
4. Höchstgebot und Anzahl Gebote an der Auktion ändern

Hat der Bieter zu wenig Gold oder schlägt ein Schritt fehl, rollt alles zurück. Niemand verliert oder gewinnt Gold.

**Auktion abschliessen** (eine zweite `@Transactional`): das Item geht an den Gewinner, das Gold an den Verkäufer, die Auktion wird als abgeschlossen markiert.

## User Stories

Die Nummern passen zu den Issues auf GitHub. Hier stehen die drei Stories, die beide Rollen, fremde Daten und gleichzeitiges Schreiben abdecken. Die übrigen Stories (1 Registrieren, 2 Anmelden, 4 Auktion abschliessen, 5 Sicherheitskonzept, 7 Jemand war schneller) stehen in den Issues #3, #4, #6, #7 und #9.

### Story 3: Mit Gold bieten (Issue #5)

Als `PLAYER` möchte ich mit meinem Gold auf eine fremde Auktion bieten, damit ich das Item gewinnen kann.

- Ein Gebot ab dem Mindestgebot mit genug Gold gibt 200. Mein Gold sinkt um den Betrag, das Gebot steht in `bids`.
- Der überbotene Bieter bekommt sein Gold im selben Moment zurück. Sein Gold ist danach so hoch wie vor seinem Gebot.
- Ein Gebot mit zu wenig Gold gibt 400. Gold, Gebote und Auktion bleiben, wie sie waren.
- Bieten zwei Personen mit derselben Version, gibt das erste 200 und das zweite 409 mit „Jemand war schneller“.

### Story 8: Meine Auktionen (Issue #10)

Als `PLAYER` möchte ich meine eigenen Auktionen sehen und eine Auktion ohne Gebote zurückziehen, damit ich meine Verkäufe im Griff habe.

- `GET /api/auctions/mine` gibt 200 und nur Auktionen, deren Verkäufer ich bin.
- Meine Auktion ohne Gebote zurückziehen gibt 204, danach ist sie nicht mehr im Markt. Mit Geboten gibt es 409.
- Eine fremde Auktion zurückziehen gibt 403, die Auktion des anderen bleibt im Markt.
- Auf die eigene Auktion bieten gibt 400.

### Story 6: Den Katalog pflegen (Issue #8)

Als `ADMIN` möchte ich Items im Katalog erfassen und ändern, damit Spieler sie versteigern können.

- Ein neues Item als `ADMIN` gibt 201, das Item steht danach im Katalog.
- Dasselbe als `PLAYER` gibt 403, der Katalog bleibt gleich. In der Oberfläche sieht `PLAYER` die Knöpfe zum Ändern nicht.
- Ohne Token gibt Ändern 401.
- Ein Item löschen, das in einer laufenden Auktion steckt, gibt 409, das Item bleibt.
