package com.example.banner.model;

import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Arrays;

/**
 * Supported placements where banners can be displayed.
 */
public enum BannerPlacement {
    HOMEPAGE("homepage"),
    CREDITCARD("creditcard");

    private final String value;

    BannerPlacement(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    /**
     * Parses a placement string case-insensitively.
     *
     * @param raw raw placement query value
     * @return matching {@link BannerPlacement}
     * @throws IllegalArgumentException if the placement is null, blank, or unsupported
     */
    public static BannerPlacement fromValue(String raw) {
        if (raw == null || raw.isBlank()) {
            throw new IllegalArgumentException("Placement must not be blank. Allowed values: homepage, creditcard");
        }
        String normalized = raw.trim().toLowerCase().replace("-", "").replace("_", "");
        return Arrays.stream(values())
                .filter(p -> p.value.equals(normalized))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Unsupported placement '" + raw + "'. Allowed values: homepage, creditcard"));
    }
}
