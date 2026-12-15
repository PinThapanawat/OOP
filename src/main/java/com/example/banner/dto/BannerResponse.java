package com.example.banner.dto;

import com.example.banner.model.IBanner;

import java.util.List;

/**
 * API response wrapper containing resolved polymorphic banners.
 */
public record BannerResponse(
        String placement,
        int total,
        List<IBanner> banners
) {
}
