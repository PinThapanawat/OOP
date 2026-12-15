package com.example.banner.service;

import com.example.banner.model.BannerPlacement;
import com.example.banner.model.HomePageBanner;
import com.example.banner.model.IBanner;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Provides banners for the {@link BannerPlacement#HOMEPAGE} placement.
 */
@Component
public class HomePageBannerProvider implements IBannerProvider {

    @Override
    public BannerPlacement supportsPlacement() {
        return BannerPlacement.HOMEPAGE;
    }

    @Override
    public List<IBanner> getBanners() {
        return List.of(
                new HomePageBanner(
                        "hp-001",
                        "Welcome to Digital Banking",
                        "Manage accounts, transfers, and rewards in one place",
                        "https://cdn.example.com/banners/homepage-welcome.png",
                        "/campaigns/digital-banking",
                        1,
                        true,
                        "hero-carousel",
                        "Explore Features",
                        5
                ),
                new HomePageBanner(
                        "hp-002",
                        "High-Yield Savings Account",
                        "Earn up to 4.5% APY with zero monthly fees",
                        "https://cdn.example.com/banners/homepage-savings.png",
                        "/products/savings",
                        2,
                        true,
                        "mid-promo",
                        "Open Account",
                        7
                )
        );
    }
}
