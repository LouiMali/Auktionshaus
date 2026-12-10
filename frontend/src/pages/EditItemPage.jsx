import { useState, useEffect } from "react";
import { useParams, useNavigate } from "react-router";
import { API_URL } from "../api";
import ItemForm from "../components/ItemForm";

function EditItemPage() {
  const { id } = useParams();
  const [item, setItem] = useState(null);
  const [isLoading, setIsLoading] = useState(true);
  const [error, setError] = useState(null);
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
      } catch (err) {
        setError(err.message);
      }
      setIsLoading(false);
    }

    loadItem();
  }, [id]);

  async function handleSave(updatedItem) {
    try {
      const response = await fetch(`${API_URL}/items/${id}`, {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(updatedItem),
      });
      if (!response.ok) {
        throw new Error(`Status ${response.status}`);
      }
      navigate("/items");
    } catch (err) {
      window.alert(`Das Item konnte nicht gespeichert werden: ${err.message}`);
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
    <section className="card">
      <h2>Item bearbeiten</h2>
      <ItemForm initialItem={item} onSave={handleSave} />
    </section>
  );
}

export default EditItemPage;
