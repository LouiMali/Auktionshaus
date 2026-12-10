import { rarityClass, rarityLabels } from "../format";

function RarityBadge({ rarity }) {
  return <span className={`badge ${rarityClass(rarity)}`}>{rarityLabels[rarity]}</span>;
}

export default RarityBadge;
