package com.example.banner.controller;

import com.example.banner.dto.BannerResponse;
import com.example.banner.model.BannerPlacement;
import com.example.banner.model.IBanner;
import com.example.banner.service.IBannerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST endpoint exposing banners filtered by placement.
 */
@RestController
@RequestMapping("/api/banners")
public class BannerController {

    private final IBannerService bannerService;

    public BannerController(IBannerService bannerService) {
        this.bannerService = bannerService;
    }

    /**
     * Returns banners for {@code placement=homepage} or {@code placement=creditcard}.
     * When {@code placement} is omitted, returns all active banners.
     */
    @GetMapping
    public ResponseEntity<BannerResponse> getBanners(
            @RequestParam(name = "placement", required = false) BannerPlacement placement) {
        List<IBanner> banners = bannerService.getBanners(placement);
        String resolvedPlacement = placement != null ? placement.getValue() : "all";
        return ResponseEntity.ok(new BannerResponse(resolvedPlacement, banners.size(), banners));
    }
}
