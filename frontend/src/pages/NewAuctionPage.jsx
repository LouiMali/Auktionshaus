import { useState, useEffect } from "react";
import { useParams, useNavigate } from "react-router";
import { API_URL } from "../api";
import { formatGold, rarityClass } from "../format";
import ItemIcon from "../components/ItemIcon";
import RarityBadge from "../components/RarityBadge";

const durations = [
  { minutes: 2, label: "2 Minuten" },
  { minutes: 5, label: "5 Minuten" },
  { minutes: 15, label: "15 Minuten" },
  { minutes: 60, label: "1 Stunde" },
  { minutes: 240, label: "4 Stunden" },
];

function NewAuctionPage() {
  const { id } = useParams();
  const [item, setItem] = useState(null);
  const [isLoading, setIsLoading] = useState(true);
  const [error, setError] = useState(null);
  const [startPrice, setStartPrice] = useState("");
  const [durationMinutes, setDurationMinutes] = useState(5);
  const [priceError, setPriceError] = useState("");
  const navigate = useNavigate();

  useEffect(() => {
    async function loadItem() {
      try {
        const response = await fetch(`${API_URL}/items/${id}`);
        if (!response.ok) {
          throw new Error(`Status ${response.status}`);
        }
        const data = await response.json();
        setItem(data);
        setStartPrice(String(data.baseValue));
      } catch (err) {
        setError(err.message);
      }
      setIsLoading(false);
    }

    loadItem();
  }, [id]);

  async function handleSubmit(e) {
    e.preventDefault();

    const price = Number(startPrice);
    if (startPrice === "" || !Number.isInteger(price) || price <= 0) {
      setPriceError("Der Startpreis ist eine ganze Zahl grösser als 0.");
      return;
    }
    setPriceError("");

    try {
      const response = await fetch(`${API_URL}/auctions`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ itemId: Number(id), startPrice: price, durationMinutes }),
      });
      if (!response.ok) {
        throw new Error(`Status ${response.status}`);
      }
      const created = await response.json();
      navigate(`/auctions/${created.id}`);
    } catch (err) {
      window.alert(`Die Auktion konnte nicht gestartet werden: ${err.message}`);
    }
  }

  if (isLoading) {
    return <p className="loading">Item wird geladen</p>;
  }

  if (error) {
    return (
      <p className="alert alert-error">
        Das Item konnte nicht geladen werden: {error}
      </p>
    );
  }

  return (
    <section className={`card ${rarityClass(item.rarity)}`}>
      <h2>Auktion starten</h2>

      <div className="row">
        <ItemIcon icon={item.icon} rarity={item.rarity} />
        <span className="title">
          <span className="item-name">{item.name}</span>
          <br />
          <span className="muted">Grundwert {formatGold(item.baseValue)} Gold</span>
        </span>
        <span className="spacer"></span>
        <RarityBadge rarity={item.rarity} />
      </div>

      <form onSubmit={handleSubmit}>
        <div className="divider">Bedingungen</div>

        <div className="form-grid">
          <div className={priceError ? "field invalid" : "field"}>
            <label htmlFor="startPrice">Startpreis in Gold</label>
            <input
              id="startPrice"
              inputMode="numeric"
              value={startPrice}
              onChange={(e) => setStartPrice(e.target.value)}
            />
            {priceError && <span className="error">{priceError}</span>}
          </div>

          <div className="field">
            <label htmlFor="duration">Dauer</label>
            <select
              id="duration"
              value={durationMinutes}
              onChange={(e) => setDurationMinutes(Number(e.target.value))}
            >
              {durations.map((duration) => (
                <option key={duration.minutes} value={duration.minutes}>
                  {duration.label}
                </option>
              ))}
            </select>
          </div>
        </div>

        <div className="row row-end">
          <button type="submit" className="btn-primary">
            Auktion starten
          </button>
        </div>
      </form>
    </section>
  );
}

export default NewAuctionPage;
