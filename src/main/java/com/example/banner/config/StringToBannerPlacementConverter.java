package com.example.banner.config;

import com.example.banner.model.BannerPlacement;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

/**
 * Converts {@code placement} request query parameters into {@link BannerPlacement}.
 */
@Component
public class StringToBannerPlacementConverter implements Converter<String, BannerPlacement> {

    @Override
    public BannerPlacement convert(String source) {
        return BannerPlacement.fromValue(source);
    }
}
