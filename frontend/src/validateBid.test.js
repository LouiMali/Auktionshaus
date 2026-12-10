import { describe, it, expect } from "vitest";
import { validateBid } from "./validateBid";

describe("validateBid", () => {
  it("nimmt ein Gebot genau auf dem Mindestgebot an", () => {
    expect(validateBid("105", 105)).toBe("");
  });

  it("meldet ein Gebot unter dem Mindestgebot", () => {
    expect(validateBid("100", 105)).toBe("Biete mindestens 105 Gold.");
  });

  it("meldet ein leeres Gebot", () => {
    expect(validateBid("", 105)).toBe("Gib ein Gebot in ganzem Gold ein.");
  });
});
