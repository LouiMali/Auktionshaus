package ch.m223.auktionshaus.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record AuctionFormDTO(
        @NotNull(message = "Wähl ein Item.")
        Long itemId,

        @NotNull(message = "Gib einen Startpreis an.")
        @Positive(message = "Der Startpreis ist grösser als 0.")
        @Max(value = 1000000, message = "Der Startpreis ist höchstens 1'000'000 Gold.")
        Long startPrice,

        @NotNull(message = "Wähl eine Dauer.")
        @Min(value = 1, message = "Eine Auktion dauert mindestens 1 Minute.")
        @Max(value = 1440, message = "Eine Auktion dauert höchstens 1 Tag.")
        Integer durationMinutes) {
}
