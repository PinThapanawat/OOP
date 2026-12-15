package com.example.banner.model;

/**
 * Abstract base implementation of {@link IBanner} encapsulating common banner attributes.
 */
public abstract class Banner implements IBanner {

    private final String id;
    private final String title;
    private final String subtitle;
    private final String imageUrl;
    private final String targetUrl;
    private final BannerPlacement placement;
    private final int priority;
    private final boolean active;

    protected Banner(
            String id,
            String title,
            String subtitle,
            String imageUrl,
            String targetUrl,
            BannerPlacement placement,
            int priority,
            boolean active) {
        this.id = id;
        this.title = title;
        this.subtitle = subtitle;
        this.imageUrl = imageUrl;
        this.targetUrl = targetUrl;
        this.placement = placement;
        this.priority = priority;
        this.active = active;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public String getSubtitle() {
        return subtitle;
    }

    @Override
    public String getImageUrl() {
        return imageUrl;
    }

    @Override
    public String getTargetUrl() {
        return targetUrl;
    }

    @Override
    public BannerPlacement getPlacement() {
        return placement;
    }

    @Override
    public int getPriority() {
        return priority;
    }

    @Override
    public boolean isActive() {
        return active;
    }
}
