package ch.m223.auktionshaus.dto;

public record ItemDTO(Long id, String category, String name, String description,
                      String icon, String rarity, int baseValue) {
}
