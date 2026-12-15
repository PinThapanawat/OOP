package com.example.banner.model;

/**
 * Specialized banner contract for homepage placements.
 */
public interface IHomePageBanner extends IBanner {

    String getSection();

    String getCtaText();

    int getAutoSlideSeconds();
}
