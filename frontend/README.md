# Auktionshaus, Frontend

Ein Auktionshaus mit React und Vite. Items und Auktionen kommen vom Backend im Ordner `backend` daneben. Die Adresse `http://localhost:8080/api` steht in `src/api.js`.

## Starten

1. Docker Desktop läuft, und das Backend ist gestartet.
2. `npm install` holt alle Pakete.
3. `npm run dev` startet die App auf http://localhost:5173.

## Prüfen

- `npm test` lässt die Tests mit Vitest laufen.
- `npm run lint` prüft den Code mit ESLint.

## Aussehen

Alles Aussehen steht in `src/auktionshaus-ui.css`. Oben in der Datei steht, welche Klassen es gibt. Die Farben stehen als Variablen in `:root`.
