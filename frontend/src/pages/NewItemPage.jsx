import { useState } from "react";
import { useNavigate } from "react-router";
import { API_URL } from "../api";
import ItemForm from "../components/ItemForm";

const emptyItem = {
  category: "",
  name: "",
  description: "",
  icon: "",
  rarity: "",
  baseValue: "",
};

function NewItemPage() {
  const [error, setError] = useState(null);
  const navigate = useNavigate();

  async function handleSave(item) {
    try {
      const response = await fetch(`${API_URL}/items`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(item),
      });
      if (!response.ok) {
        throw new Error(`Status ${response.status}`);
      }
      navigate("/items");
    } catch (err) {
      setError(err.message);
    }
  }

  return (
    <section className="card">
      <h2>Neues Item</h2>

      {error && (
        <p className="alert alert-error">
          Das Item konnte nicht gespeichert werden: {error}
        </p>
      )}

      <ItemForm initialItem={emptyItem} onSave={handleSave} />
    </section>
  );
}

export default NewItemPage;
