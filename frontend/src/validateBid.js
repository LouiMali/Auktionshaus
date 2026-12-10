// Prüft ein Gebot schon im Browser. Der Server prüft es trotzdem nochmals,
// denn wer will, schickt seine Anfrage auch an der Oberfläche vorbei.
export function validateBid(amount, minimumBid) {
  const value = Number(amount);

  if (amount === "" || !Number.isInteger(value)) {
    return "Gib ein Gebot in ganzem Gold ein.";
  }
  if (value < minimumBid) {
    return `Biete mindestens ${minimumBid} Gold.`;
  }
  return "";
}
