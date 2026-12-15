package com.example.banner.model;

/**
 * Specialized banner contract for credit card placements.
 */
public interface ICreditCardBanner extends IBanner {

    String getCardName();

    String getCardNetwork();

    String getRewardSummary();

    String getAnnualFee();

    String getPromoCode();
}
