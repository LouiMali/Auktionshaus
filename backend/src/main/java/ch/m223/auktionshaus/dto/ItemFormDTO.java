package ch.m223.auktionshaus.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record ItemFormDTO(
        @NotBlank(message = "Wähl eine Kategorie.")
        String category,

        @NotBlank(message = "Gib dem Item einen Namen.")
        @Size(max = 40, message = "Der Name hat höchstens 40 Zeichen.")
        String name,

        @Size(max = 200, message = "Die Beschreibung hat höchstens 200 Zeichen.")
        String description,

        @NotBlank(message = "Wähl ein Symbol.")
        String icon,

        @NotBlank(message = "Wähl eine Seltenheit.")
        String rarity,

        @NotNull(message = "Gib einen Grundwert an.")
        @Positive(message = "Der Grundwert ist grösser als 0.")
        @Max(value = 100000, message = "Der Grundwert ist höchstens 100'000 Gold.")
        Integer baseValue) {
}
