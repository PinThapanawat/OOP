package com.example.banner.model;

/**
 * Concrete banner displayed on credit card pages or offers sections.
 */
public class CreditCardBanner extends Banner implements ICreditCardBanner {

    private final String cardName;
    private final String cardNetwork;
    private final String rewardSummary;
    private final String annualFee;
    private final String promoCode;

    public CreditCardBanner(
            String id,
            String title,
            String subtitle,
            String imageUrl,
            String targetUrl,
            int priority,
            boolean active,
            String cardName,
            String cardNetwork,
            String rewardSummary,
            String annualFee,
            String promoCode) {
        super(id, title, subtitle, imageUrl, targetUrl, BannerPlacement.CREDITCARD, priority, active);
        this.cardName = cardName;
        this.cardNetwork = cardNetwork;
        this.rewardSummary = rewardSummary;
        this.annualFee = annualFee;
        this.promoCode = promoCode;
    }

    @Override
    public String getCardName() {
        return cardName;
    }

    @Override
    public String getCardNetwork() {
        return cardNetwork;
    }

    @Override
    public String getRewardSummary() {
        return rewardSummary;
    }

    @Override
    public String getAnnualFee() {
        return annualFee;
    }

    @Override
    public String getPromoCode() {
        return promoCode;
    }
}
