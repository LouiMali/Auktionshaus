import { rarityClass } from "../format";

function ItemIcon({ icon, rarity, large }) {
  const size = large ? " large" : "";

  return (
    <span className={`item-icon ${rarityClass(rarity)}${size}`} aria-hidden="true">
      {icon}
    </span>
  );
}

export default ItemIcon;
