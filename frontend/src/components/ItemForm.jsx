import { useState } from "react";
import { validateItem } from "../validateItem";
import { rarities, rarityLabels } from "../format";

const categories = ["Waffe", "Rüstung", "Trank", "Schatz"];
const icons = ["🗡️", "⚔️", "🏹", "🔨", "🛡️", "🧥", "🧪", "⚗️", "💍", "👑", "💎", "📜", "🔮", "🐉", "🪶", "🗝️"];

function ItemForm({ initialItem, onSave }) {
  const [category, setCategory] = useState(initialItem.category);
  const [name, setName] = useState(initialItem.name);
  const [description, setDescription] = useState(initialItem.description ?? "");
  const [icon, setIcon] = useState(initialItem.icon);
  const [rarity, setRarity] = useState(initialItem.rarity);
  const [baseValue, setBaseValue] = useState(String(initialItem.baseValue));
  const [errors, setErrors] = useState({});

  function handleSubmit(e) {
    e.preventDefault();

    const newErrors = validateItem({ category, name, icon, rarity, baseValue });
    setErrors(newErrors);

    if (Object.values(newErrors).some((error) => error !== "")) {
      return;
    }

    onSave({ category, name, description, icon, rarity, baseValue: Number(baseValue) });
  }

  return (
    <form onSubmit={handleSubmit}>
      <div className={errors.name ? "field invalid" : "field"}>
        <label htmlFor="name">Name</label>
        <input id="name" value={name} onChange={(e) => setName(e.target.value)} />
        {errors.name && <span className="error">{errors.name}</span>}
      </div>

      <div className="form-grid">
        <div className={errors.category ? "field invalid" : "field"}>
          <label htmlFor="category">Kategorie</label>
          <select id="category" value={category} onChange={(e) => setCategory(e.target.value)}>
            <option value="">Bitte wählen</option>
            {categories.map((name) => (
              <option key={name}>{name}</option>
            ))}
          </select>
          {errors.category && <span className="error">{errors.category}</span>}
        </div>

        <div className={errors.rarity ? "field invalid" : "field"}>
          <label htmlFor="rarity">Seltenheit</label>
          <select id="rarity" value={rarity} onChange={(e) => setRarity(e.target.value)}>
            <option value="">Bitte wählen</option>
            {rarities.map((value) => (
              <option key={value} value={value}>
                {rarityLabels[value]}
              </option>
            ))}
          </select>
          {errors.rarity && <span className="error">{errors.rarity}</span>}
        </div>
      </div>

      <fieldset>
        <legend>Symbol</legend>
        <div className="icon-picker">
          {icons.map((value) => (
            <button
              key={value}
              type="button"
              aria-pressed={icon === value}
              onClick={() => setIcon(value)}
            >
              {value}
            </button>
          ))}
        </div>
        {errors.icon && <span className="error">{errors.icon}</span>}
      </fieldset>

      <div className="field">
        <label htmlFor="description">Beschreibung</label>
        <textarea
          id="description"
          value={description}
          maxLength={200}
          onChange={(e) => setDescription(e.target.value)}
        />
        <span className="hint">Freiwillig, höchstens 200 Zeichen.</span>
      </div>

      <div className={errors.baseValue ? "field invalid" : "field"}>
        <label htmlFor="baseValue">Grundwert in Gold</label>
        <input
          id="baseValue"
          inputMode="numeric"
          value={baseValue}
          onChange={(e) => setBaseValue(e.target.value)}
        />
        {errors.baseValue && <span className="error">{errors.baseValue}</span>}
      </div>

      <div className="row row-end">
        <button type="submit" className="btn-primary">
          Speichern
        </button>
      </div>
    </form>
  );
}

export default ItemForm;
