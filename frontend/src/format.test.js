import { describe, it, expect } from "vitest";
import { formatGold, remainingTime, rarityClass } from "./format";

describe("formatGold", () => {
  it("trennt Tausender wie in der Schweiz", () => {
    expect(formatGold(12500)).toBe("12’500");
  });
});

describe("remainingTime", () => {
  const now = new Date("2026-12-10T12:00:00Z").getTime();

  it("zeigt Minuten und Sekunden", () => {
    expect(remainingTime("2026-12-10T12:02:05Z", now)).toBe("2 min 05 s");
  });

  it("zeigt Stunden ab einer Stunde", () => {
    expect(remainingTime("2026-12-10T13:30:00Z", now)).toBe("1 h 30 min");
  });

  it("meldet eine abgelaufene Auktion als beendet", () => {
    expect(remainingTime("2026-12-10T11:59:59Z", now)).toBe("beendet");
  });
});

describe("rarityClass", () => {
  it("macht aus der Seltenheit die Klasse für die Farbe", () => {
    expect(rarityClass("LEGENDAER")).toBe("rarity-legendaer");
  });
});
