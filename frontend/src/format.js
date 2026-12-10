export const rarities = ["GEWOEHNLICH", "SELTEN", "EPISCH", "LEGENDAER"];

export const rarityLabels = {
  GEWOEHNLICH: "Gewöhnlich",
  SELTEN: "Selten",
  EPISCH: "Episch",
  LEGENDAER: "Legendär",
};

// "EPISCH" wird zur Klasse "rarity-episch" aus auktionshaus-ui.css
export function rarityClass(rarity) {
  return `rarity-${rarity.toLowerCase()}`;
}

// 12500 wird zu 12’500, wie in der Schweiz. Von Hand statt mit Intl,
// damit jeder Browser und jede Node-Version dasselbe Zeichen liefert.
export function formatGold(amount) {
  return String(amount).replace(/\B(?=(\d{3})+(?!\d))/g, "’");
}

// Wie lange eine Auktion noch läuft, endsAt kommt vom Server, now ist Date.now()
export function remainingTime(endsAt, now) {
  const seconds = Math.floor((new Date(endsAt).getTime() - now) / 1000);
  if (seconds <= 0) {
    return "beendet";
  }
  if (seconds < 60) {
    return `${seconds} s`;
  }
  const minutes = Math.floor(seconds / 60);
  if (minutes < 60) {
    return `${minutes} min ${String(seconds % 60).padStart(2, "0")} s`;
  }
  const hours = Math.floor(minutes / 60);
  return `${hours} h ${String(minutes % 60).padStart(2, "0")} min`;
}
