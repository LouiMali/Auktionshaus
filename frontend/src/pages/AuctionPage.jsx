import { useState, useEffect } from "react";
import { useParams, Link } from "react-router";
import { API_URL } from "../api";
import { formatGold, rarityClass } from "../format";
import { validateBid } from "../validateBid";
import ItemIcon from "../components/ItemIcon";
import RarityBadge from "../components/RarityBadge";
import Countdown from "../components/Countdown";

function AuctionPage() {
  const { id } = useParams();
  const [auction, setAuction] = useState(null);
  const [isLoading, setIsLoading] = useState(true);
  const [error, setError] = useState(null);
  const [amount, setAmount] = useState("");
  const [bidError, setBidError] = useState("");
  const [success, setSuccess] = useState(null);

  useEffect(() => {
    async function loadAuction() {
      try {
        const response = await fetch(`${API_URL}/auctions/${id}`);
        if (!response.ok) {
          throw new Error(`Status ${response.status}`);
        }
        const data = await response.json();
        setAuction(data);
        setAmount(String(data.minimumBid));
      } catch (err) {
        setError(err.message);
      }
      setIsLoading(false);
    }

    loadAuction();
  }, [id]);

  async function handleBid(e) {
    e.preventDefault();
    setSuccess(null);

    const message = validateBid(amount, auction.minimumBid);
    setBidError(message);
    if (message) {
      return;
    }

    try {
      const response = await fetch(`${API_URL}/auctions/${id}/bids`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ amount: Number(amount) }),
      });
      if (response.status === 400) {
        const body = await response.json();
        setBidError(body.errors.amount ?? body.message);
        return;
      }
      if (!response.ok) {
        throw new Error(`Status ${response.status}`);
      }
      const updated = await response.json();
      setAuction(updated);
      setAmount(String(updated.minimumBid));
      setSuccess(`Dein Gebot über ${formatGold(updated.currentBid)} Gold ist das höchste.`);
    } catch (err) {
      setBidError(`Das Gebot konnte nicht gespeichert werden: ${err.message}`);
    }
  }

  if (isLoading) {
    return <p className="loading">Auktion wird geladen</p>;
  }

  if (error) {
    return (
      <p className="alert alert-error">
        Die Auktion konnte nicht geladen werden: {error}
      </p>
    );
  }

  const { itemName, itemIcon, itemDescription, rarity, category, startPrice, currentBid, minimumBid, bidCount, endsAt, open } =
    auction;

  return (
    <>
      <p>
        <Link to="/market">← Zurück zum Markt</Link>
      </p>

      <div className="auction-detail">
        <section className={`card ${rarityClass(rarity)}`}>
          <div className="head">
            <ItemIcon icon={itemIcon} rarity={rarity} large />
            <div>
              <h2>{itemName}</h2>
              <div className="row">
                <RarityBadge rarity={rarity} />
                <span className="badge">{category}</span>
              </div>
            </div>
          </div>

          {itemDescription && <blockquote>{itemDescription}</blockquote>}

          <div className="stats">
            <div>
              <b>{formatGold(startPrice)}</b>
              <span>Startpreis</span>
            </div>
            <div>
              <b>{bidCount}</b>
              <span>{bidCount === 1 ? "Gebot" : "Gebote"}</span>
            </div>
            <div>
              <b>
                <Countdown endsAt={endsAt} />
              </b>
              <span>Restzeit</span>
            </div>
          </div>
        </section>

        <section className="card">
          <span className="label">{currentBid === null ? "Startpreis" : "Höchstgebot"}</span>
          <p className="price large">{formatGold(currentBid ?? startPrice)}</p>

          {success && <p className="alert alert-success">{success}</p>}

          {open ? (
            <form onSubmit={handleBid}>
              <div className={bidError ? "field invalid" : "field"}>
                <label htmlFor="amount">Dein Gebot in Gold</label>
                <input
                  id="amount"
                  inputMode="numeric"
                  value={amount}
                  onChange={(e) => setAmount(e.target.value)}
                />
                {bidError ? (
                  <span className="error">{bidError}</span>
                ) : (
                  <span className="hint">Mindestens {formatGold(minimumBid)} Gold.</span>
                )}
              </div>
              <button type="submit" className="btn-primary btn-block btn-lg">
                Bieten
              </button>
            </form>
          ) : (
            <p className="alert alert-warning">Diese Auktion ist vorbei.</p>
          )}
        </section>
      </div>
    </>
  );
}

export default AuctionPage;
