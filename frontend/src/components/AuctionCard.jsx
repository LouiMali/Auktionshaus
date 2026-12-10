import { Link } from "react-router";
import { formatGold, rarityClass } from "../format";
import ItemIcon from "./ItemIcon";
import Countdown from "./Countdown";

function AuctionCard({ auction }) {
  const { id, itemName, itemIcon, rarity, category, startPrice, currentBid, bidCount, endsAt, open } =
    auction;
  const closed = open ? "" : " closed";

  return (
    <Link to={`/auctions/${id}`} className={`auction-card ${rarityClass(rarity)}${closed}`}>
      <div className="top">
        <ItemIcon icon={itemIcon} rarity={rarity} />
        <div>
          <span className="item-name">{itemName}</span>
          <span className="muted">
            {category} · {bidCount === 1 ? "1 Gebot" : `${bidCount} Gebote`}
          </span>
        </div>
      </div>

      <div className="bottom">
        <div>
          <span className="label">{currentBid === null ? "Startpreis" : "Höchstgebot"}</span>
          <span className="price">{formatGold(currentBid ?? startPrice)}</span>
        </div>
        <Countdown endsAt={endsAt} />
      </div>
    </Link>
  );
}

export default AuctionCard;
