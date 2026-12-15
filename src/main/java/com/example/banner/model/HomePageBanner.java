package com.example.banner.model;

/**
 * Concrete banner displayed on the homepage.
 */
public class HomePageBanner extends Banner implements IHomePageBanner {

    private final String section;
    private final String ctaText;
    private final int autoSlideSeconds;

    public HomePageBanner(
            String id,
            String title,
            String subtitle,
            String imageUrl,
            String targetUrl,
            int priority,
            boolean active,
            String section,
            String ctaText,
            int autoSlideSeconds) {
        super(id, title, subtitle, imageUrl, targetUrl, BannerPlacement.HOMEPAGE, priority, active);
        this.section = section;
        this.ctaText = ctaText;
        this.autoSlideSeconds = autoSlideSeconds;
    }

    @Override
    public String getSection() {
        return section;
    }

    @Override
    public String getCtaText() {
        return ctaText;
    }

    @Override
    public int getAutoSlideSeconds() {
        return autoSlideSeconds;
    }
}
