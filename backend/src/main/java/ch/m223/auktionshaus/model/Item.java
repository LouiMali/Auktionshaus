package ch.m223.auktionshaus.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "items")
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Category category;

    private String name;

    private String description;

    private String icon;

    @Enumerated(EnumType.STRING)
    private Rarity rarity;

    private int baseValue;

    public Item() {
    }

    public Item(Category category, String name, String description, String icon, Rarity rarity, int baseValue) {
        this.category = category;
        this.name = name;
        this.description = description;
        this.icon = icon;
        this.rarity = rarity;
        this.baseValue = baseValue;
    }

    public Long getId() {
        return id;
    }

    public Category getCategory() {
        return category;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getIcon() {
        return icon;
    }

    public Rarity getRarity() {
        return rarity;
    }

    public int getBaseValue() {
        return baseValue;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public void setRarity(Rarity rarity) {
        this.rarity = rarity;
    }

    public void setBaseValue(int baseValue) {
        this.baseValue = baseValue;
    }
}
