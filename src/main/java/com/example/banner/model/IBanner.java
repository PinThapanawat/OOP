package com.example.banner.model;

/**
 * Root contract for all promotional banners across placements.
 */
public interface IBanner {

    String getId();

    String getTitle();

    String getSubtitle();

    String getImageUrl();

    String getTargetUrl();

    BannerPlacement getPlacement();

    int getPriority();

    boolean isActive();
}
