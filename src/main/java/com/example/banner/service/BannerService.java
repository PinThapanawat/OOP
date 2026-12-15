package com.example.banner.service;

import com.example.banner.model.BannerPlacement;
import com.example.banner.model.IBanner;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Resolves banners by delegating polymorphically to registered {@link IBannerProvider} beans.
 */
@Service
public class BannerService implements IBannerService {

    private final Map<BannerPlacement, IBannerProvider> providersByPlacement;

    public BannerService(List<IBannerProvider> providers) {
        this.providersByPlacement = new EnumMap<>(BannerPlacement.class);
        for (IBannerProvider provider : providers) {
            this.providersByPlacement.put(provider.supportsPlacement(), provider);
        }
    }

    @Override
    public List<IBanner> getBanners(BannerPlacement placement) {
        if (placement == null) {
            return getAllBanners();
        }
        IBannerProvider provider = providersByPlacement.get(placement);
        if (provider == null) {
            throw new IllegalArgumentException("No banner provider registered for placement: " + placement);
        }
        return filterAndSort(provider.getBanners());
    }

    @Override
    public List<IBanner> getAllBanners() {
        return filterAndSort(
                providersByPlacement.values().stream()
                        .flatMap(provider -> provider.getBanners().stream())
                        .toList()
        );
    }

    private List<IBanner> filterAndSort(List<IBanner> banners) {
        return banners.stream()
                .filter(IBanner::isActive)
                .sorted(Comparator.comparingInt(IBanner::getPriority))
                .toList();
    }
}
