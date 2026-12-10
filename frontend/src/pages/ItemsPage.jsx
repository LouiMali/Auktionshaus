import { useState, useEffect } from "react";
import { Link } from "react-router";
import { API_URL } from "../api";
import { formatGold, rarityClass } from "../format";
import ItemIcon from "../components/ItemIcon";
import RarityBadge from "../components/RarityBadge";

function ItemsPage({ isLoggedIn }) {
  const [items, setItems] = useState([]);
  const [isLoading, setIsLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    async function loadItems() {
      try {
        const response = await fetch(`${API_URL}/items`);
        if (!response.ok) {
          throw new Error(`Status ${response.status}`);
        }
        const data = await response.json();
        setItems(data);
      } catch (err) {
        setError(err.message);
      }
      setIsLoading(false);
    }

    loadItems();
  }, []);

  async function handleDelete(id) {
    if (!window.confirm("Dieses Item wirklich aus dem Katalog löschen?")) {
      return;
    }

    try {
      const response = await fetch(`${API_URL}/items/${id}`, {
        method: "DELETE",
      });
      if (response.status === 409) {
        const body = await response.json();
        throw new Error(body.message);
      }
      if (!response.ok) {
        throw new Error(`Status ${response.status}`);
      }
      setItems(items.filter((item) => item.id !== id));
    } catch (err) {
      window.alert(`Das Item konnte nicht gelöscht werden: ${err.message}`);
    }
  }

  if (isLoading) {
    return <p className="loading">Katalog wird geladen</p>;
  }

  if (error) {
    return (
      <p className="alert alert-error">
        Der Katalog konnte nicht geladen werden: {error}
      </p>
    );
  }

  return (
    <>
      <div className="row">
        <h2>Der Katalog</h2>
        <span className="spacer"></span>
        {isLoggedIn && (
          <Link className="btn btn-primary" to="/items/new">
            Neues Item
          </Link>
        )}
      </div>
      <p className="muted">{items.length} Items</p>

      <ul className="list">
        {items.map((item) => (
          <li key={item.id} className={rarityClass(item.rarity)}>
            <ItemIcon icon={item.icon} rarity={item.rarity} />
            <span className="title">
              <span className="item-name">{item.name}</span>
              <small>{item.description}</small>
            </span>
            <span className="meta">
              <RarityBadge rarity={item.rarity} />
              <span className="badge">{item.category}</span>
              <span className="score">
                <b>{formatGold(item.baseValue)}</b> Gold
              </span>
            </span>
            {isLoggedIn && (
              <span className="actions">
                <Link className="btn btn-primary" to={`/items/${item.id}/auction`}>
                  Versteigern
                </Link>
                <Link className="btn" to={`/items/${item.id}/edit`}>
                  Bearbeiten
                </Link>
                <button className="btn-danger" onClick={() => handleDelete(item.id)}>
                  Löschen
                </button>
              </span>
            )}
          </li>
        ))}
      </ul>

      {!isLoggedIn && (
        <p className="muted">Melde dich an, um den Katalog zu pflegen und Auktionen zu starten.</p>
      )}
    </>
  );
}

export default ItemsPage;
