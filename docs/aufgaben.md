# Aufgaben: vom Startpunkt zum Auktionshaus für viele Benutzer

Der Startpunkt kann schon Items verwalten, Auktionen starten und Gebote annehmen. Was ihr baut, sind genau die Teile aus Modul 223, Block für Block wie in der Quiz-App. Die Klassen in der Quiz-App nach 06B sind euer Muster.

## Die Aufgaben nach Block

| Block | Was ihr baut | Muster in der Quiz-App |
|---|---|---|
| 01B | `AppUser` mit `@Entity`, Enum `Role` mit `PLAYER` und `ADMIN`, `AppUserRepository`, `RegisterRequest`, `AppUserDTO`. Registrierung mit BCrypt, `UNIQUE (username)`. Neu gegenüber dem Quiz: jede Person bekommt beim Registrieren 1000 Gold und wählt eine Fraktion, `sonnenwacht` oder `aschenfaust` | `AppUser`, `AppUserService.register` |
| 02A | `SecurityConfig` mit `SecurityFilterChain`, Resource Server, `TokenService`, `AuthController` mit `/api/auth/login`, falsches Passwort gibt 401 | `SecurityConfig`, `TokenService` |
| 02B | Die Rolle aus dem Token. Nur `ADMIN` ändert den Katalog (`POST`, `PUT`, `DELETE` auf `/api/items/**`), bieten und versteigern darf jede angemeldete Person. `docs/permissions.md` | `QuestionController`, `permissions.md` |
| 03A | `AuthContext`, `AuthProvider`, `useAuth`, Token im `sessionStorage`, `apiFetch` mit `Bearer`, bei 401 abmelden. Das Login im Klartext in `LoginPage` fliegt raus | `api.js`, `AuthProvider.jsx` |
| 03B | `RegisterPage` mit Fraktionswahl und Meldung pro Feld, `RequireLogin` mit `useAuth`, `RequireRole`, Navigation pro Rolle. Die Fraktion färbt die App: `data-faction` auf `<main>`, siehe `frontend/README.md` | `RegisterPage.jsx`, `RequireRole.jsx` |
| 04A | **Die Transaktion.** Eine Auktion gehört einem Verkäufer, ein Gebot einem Bieter. `placeBid` zieht dem Bieter das Gold ab, gibt dem überbotenen Bieter sein Gold zurück und speichert das Gebot als eigene Zeile in `bids`, alles in einer `@Transactional`. Hat der Bieter zu wenig Gold, rollt alles zurück | `GameService.saveGame` |
| 04B | `@Version` an `Auction`. Das Frontend schickt die Version mit, eine alte Version gibt 409 und in der Oberfläche „Jemand war schneller“ | `Question` mit `@Version`, `QuestionChangedException` |
| 05A | Der Benutzer kommt aus dem Token, nie aus der Adresse. `GET /api/auctions/mine` und `GET /api/bids/mine`. Eine fremde Auktion ohne Gebote zurückziehen gibt 403, auf die eigene bieten gibt 400. Profil mit Gold und Rangliste nach Vermögen | `GameController.getMyGames`, `ProfilePage.jsx` |
| 05B | `docs/test-spec.md` und Tests: mindestens einer für 401 oder 403, einer für fremde Daten, einer für 409, dazu zwei Tests im Frontend | `AppUserControllerTest`, `GameServiceTest`, `QuestionConflictTest` |
| 06A | Gold ändert sich atomar, Constraint `gold >= 0` in der Datenbank, `docs/transactions.md` | `PlayerStats.addGame`, `transactions.md` |
| 06B | `docs/security-concept.md`, `docs/architecture.md`, Passwort der Testbenutzer in `secrets.properties` und Bruno-`.env`, beides in `.gitignore` | `security-concept.md`, `DataSeeder` |

Ein Detail für 04A: Wer eine Auktion gewinnt, bekommt das Item erst, wenn sie vorbei ist. Am einfachsten schliesst ihr eine Auktion ab, sobald jemand sie nach dem Ende lädt, oder mit einem `@Scheduled`-Job. Auch das ist eine Transaktion: Item zum Gewinner, Gold zum Verkäufer.

## Wer was baut

Aufgeteilt nach Funktionen, wie es „Git im Team“ empfiehlt. Wer eine Funktion von der Datenbank bis zur Oberfläche baut, kann sie in der Prüfung erklären.

| Funktion | Blöcke | Person |
|---|---|---|
| Registrieren und Anmelden, Backend und Frontend, Sicherheitskonzept | 01B, 02A, 03A, 06B | Louis |
| Rollen, geschützte Seiten, Registrierung mit Fraktion | 02B, 03B | MAFernCosta |
| Bieten mit Gold als Transaktion, Constraint `gold >= 0` | 04A, 06A | Louis |
| Gleichzeitig bieten mit `@Version` und 409 | 04B | MAFernCosta |
| Eigene Auktionen und Gebote, Profil, Rangliste | 05A | MAFernCosta |
| Tests für die eigenen Funktionen, Testspezifikation | 05B | beide |
| Dokumentation in Word als PDF | | beide, nie gleichzeitig auf zwei Branches |

Was aufeinander aufbaut: 02A braucht 01B, 02B und 03A brauchen 02A, 04A und 05A brauchen den `AppUser`. `SecurityConfig` und `App.jsx` braucht ihr beide, diese Dateien ändert ihr nach Absprache.

## Regeln aus dem Raster

- `main` läuft immer. Jede Änderung kommt auf einem eigenen Branch, zum Beispiel `louis/login` oder `mafern/version-409`, und über einen Pull Request, den die andere Person ansieht und mergt.
- Mindestens 4 Pull Requests, und jede Person hat mindestens 8 eigene Commits. Jede Nachricht sagt, was sich geändert hat.
- Kein `target`, kein `node_modules`, kein `.idea` und kein Passwort eines Testbenutzers im Repository.
- Fehler kommen als 400, 401, 403, 404 oder 409, nie als 500.
- Gebt in der Dokumentation unter „Hilfen und KI“ an, dass dieser Startpunkt (Katalog, Markt, Design) mit KI erstellt wurde.
