package com.example.banner.service;

import com.example.banner.model.BannerPlacement;
import com.example.banner.model.CreditCardBanner;
import com.example.banner.model.IBanner;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Provides banners for the {@link BannerPlacement#CREDITCARD} placement.
 */
@Component
public class CreditCardBannerProvider implements IBannerProvider {

    @Override
    public BannerPlacement supportsPlacement() {
        return BannerPlacement.CREDITCARD;
    }

    @Override
    public List<IBanner> getBanners() {
        return List.of(
                new CreditCardBanner(
                        "cc-001",
                        "Platinum Cashback Card",
                        "Get 5% cashback on dining and online shopping",
                        "https://cdn.example.com/banners/creditcard-platinum.png",
                        "/credit-cards/platinum-cashback",
                        1,
                        true,
                        "Platinum Cashback",
                        "VISA",
                        "5% cashback on dining & e-commerce",
                        "Waived first year",
                        "PLATINUM5"
                ),
                new CreditCardBanner(
                        "cc-002",
                        "Titanium Travel Rewards",
                        "Earn 3x miles on every flight and hotel booking",
                        "https://cdn.example.com/banners/creditcard-travel.png",
                        "/credit-cards/titanium-travel",
                        2,
                        true,
                        "Titanium Travel",
                        "MASTERCARD",
                        "3x travel miles + airport lounge access",
                        "$95 / year",
                        "FLY3X"
                )
        );
    }
}
