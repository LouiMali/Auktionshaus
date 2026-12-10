import { describe, it, expect } from "vitest";
import { validateItem } from "./validateItem";

const sonnenklinge = {
  category: "Waffe",
  name: "Sonnenklinge",
  description: "Leuchtet, sobald die Sonne aufgeht.",
  icon: "⚔️",
  rarity: "EPISCH",
  baseValue: "250",
};

describe("validateItem", () => {
  it("nimmt ein vollständiges Item an", () => {
    const errors = validateItem(sonnenklinge);

    expect(Object.values(errors).every((error) => error === "")).toBe(true);
  });

  it("meldet einen Namen aus Leerzeichen", () => {
    const errors = validateItem({ ...sonnenklinge, name: "   " });

    expect(errors.name).toBe("Gib dem Item einen Namen.");
  });

  it("meldet einen Grundwert von 0", () => {
    const errors = validateItem({ ...sonnenklinge, baseValue: "0" });

    expect(errors.baseValue).toBe("Der Grundwert ist eine ganze Zahl grösser als 0.");
  });
});
