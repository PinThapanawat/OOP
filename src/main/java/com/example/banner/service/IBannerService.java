package com.example.banner.service;

import com.example.banner.model.BannerPlacement;
import com.example.banner.model.IBanner;

import java.util.List;

/**
 * Service contract for retrieving active banners.
 */
public interface IBannerService {

    List<IBanner> getBanners(BannerPlacement placement);

    List<IBanner> getAllBanners();
}
