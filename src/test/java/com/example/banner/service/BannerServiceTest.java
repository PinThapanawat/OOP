package com.example.banner.service;

import com.example.banner.model.Banner;
import com.example.banner.model.BannerPlacement;
import com.example.banner.model.CreditCardBanner;
import com.example.banner.model.HomePageBanner;
import com.example.banner.model.IBanner;
import com.example.banner.model.ICreditCardBanner;
import com.example.banner.model.IHomePageBanner;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class BannerServiceTest {

    private final BannerService bannerService = new BannerService(List.of(
            new HomePageBannerProvider(),
            new CreditCardBannerProvider()
    ));

    @Test
    void homepageBannersImplementIHomePageBannerAndIBanner() {
        List<IBanner> banners = bannerService.getBanners(BannerPlacement.HOMEPAGE);

        assertThat(banners).hasSize(2);
        assertThat(banners).allSatisfy(banner -> {
            assertThat(banner).isInstanceOf(IBanner.class);
            assertThat(banner).isInstanceOf(Banner.class);
            assertThat(banner).isInstanceOf(IHomePageBanner.class);
            assertThat(banner).isInstanceOf(HomePageBanner.class);
            assertThat(banner.getPlacement()).isEqualTo(BannerPlacement.HOMEPAGE);
            assertThat(banner.isActive()).isTrue();
        });
    }

    @Test
    void creditCardBannersImplementICreditCardBannerAndIBanner() {
        List<IBanner> banners = bannerService.getBanners(BannerPlacement.CREDITCARD);

        assertThat(banners).hasSize(2);
        assertThat(banners).allSatisfy(banner -> {
            assertThat(banner).isInstanceOf(IBanner.class);
            assertThat(banner).isInstanceOf(Banner.class);
            assertThat(banner).isInstanceOf(ICreditCardBanner.class);
            assertThat(banner).isInstanceOf(CreditCardBanner.class);
            assertThat(banner.getPlacement()).isEqualTo(BannerPlacement.CREDITCARD);
            assertThat(banner.isActive()).isTrue();
        });
    }

    @Test
    void filtersInactiveBannersAndSortsByPriority() {
        IBannerProvider customProvider = new IBannerProvider() {
            @Override
            public BannerPlacement supportsPlacement() {
                return BannerPlacement.HOMEPAGE;
            }

            @Override
            public List<IBanner> getBanners() {
                return List.of(
                        new HomePageBanner("b2", "Second", "Sub", "img2", "/2", 20, true, "hero", "Go", 5),
                        new HomePageBanner("b0", "Hidden", "Sub", "img0", "/0", 1, false, "hero", "Go", 5),
                        new HomePageBanner("b1", "First", "Sub", "img1", "/1", 5, true, "hero", "Go", 5)
                );
            }
        };

        BannerService service = new BannerService(List.of(customProvider));
        List<IBanner> result = service.getBanners(BannerPlacement.HOMEPAGE);

        assertThat(result).extracting(IBanner::getId).containsExactly("b1", "b2");
    }

    @Test
    void invalidPlacementStringThrowsIllegalArgumentException() {
        assertThatThrownBy(() -> BannerPlacement.fromValue("unknown"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Allowed values: homepage, creditcard");
    }
}
