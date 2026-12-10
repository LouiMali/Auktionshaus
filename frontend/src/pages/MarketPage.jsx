import { useState, useEffect } from "react";
import { API_URL } from "../api";
import AuctionCard from "../components/AuctionCard";

function MarketPage() {
  const [auctions, setAuctions] = useState([]);
  const [isLoading, setIsLoading] = useState(true);
  const [error, setError] = useState(null);
  const [reload, setReload] = useState(0);

  useEffect(() => {
    async function loadAuctions() {
      try {
        const response = await fetch(`${API_URL}/auctions`);
        if (!response.ok) {
          throw new Error(`Status ${response.status}`);
        }
        const data = await response.json();
        setAuctions(data);
        setError(null);
      } catch (err) {
        setError(err.message);
      }
      setIsLoading(false);
    }

    loadAuctions();
  }, [reload]);

  if (isLoading) {
    return <p className="loading">Auktionen werden geladen</p>;
  }

  if (error) {
    return (
      <p className="alert alert-error">
        Die Auktionen konnten nicht geladen werden: {error}
      </p>
    );
  }

  const running = auctions.filter((auction) => auction.open);
  const finished = auctions.filter((auction) => !auction.open);

  return (
    <>
      <div className="row">
        <h2>Der Markt</h2>
        <span className="spacer"></span>
        <button className="btn-ghost" onClick={() => setReload(reload + 1)}>
          Aktualisieren
        </button>
      </div>
      <p className="muted">
        {running.length === 1 ? "1 Auktion läuft" : `${running.length} Auktionen laufen`}
      </p>

      {running.length === 0 ? (
        <p className="empty">Gerade läuft keine Auktion. Starte eine aus dem Katalog.</p>
      ) : (
        <div className="auctions">
          {running.map((auction) => (
            <AuctionCard key={auction.id} auction={auction} />
          ))}
        </div>
      )}

      {finished.length > 0 && (
        <>
          <div className="divider">Beendet</div>
          <div className="auctions">
            {finished.map((auction) => (
              <AuctionCard key={auction.id} auction={auction} />
            ))}
          </div>
        </>
      )}
    </>
  );
}

export default MarketPage;
