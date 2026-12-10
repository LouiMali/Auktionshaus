package ch.m223.auktionshaus.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record BidFormDTO(
        @NotNull(message = "Gib ein Gebot ein.")
        @Positive(message = "Ein Gebot ist grösser als 0.")
        Long amount) {
}
