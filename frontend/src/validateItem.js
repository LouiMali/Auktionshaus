export function validateItem(item) {
  const { category, name, icon, rarity, baseValue } = item;
  const value = Number(baseValue);

  return {
    category: category === "" ? "Wähl eine Kategorie." : "",
    name: name.trim() === "" ? "Gib dem Item einen Namen." : "",
    icon: icon === "" ? "Wähl ein Symbol." : "",
    rarity: rarity === "" ? "Wähl eine Seltenheit." : "",
    baseValue:
      baseValue === "" || !Number.isInteger(value) || value <= 0
        ? "Der Grundwert ist eine ganze Zahl grösser als 0."
        : "",
  };
}
