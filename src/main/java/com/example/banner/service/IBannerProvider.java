package com.example.banner.service;

import com.example.banner.model.BannerPlacement;
import com.example.banner.model.IBanner;

import java.util.List;

/**
 * Strategy contract for supplying banners for a specific {@link BannerPlacement}.
 */
public interface IBannerProvider {

    BannerPlacement supportsPlacement();

    List<IBanner> getBanners();
}
