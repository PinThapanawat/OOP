# Spring Boot Banner Service (OOP Design)

A Spring Boot REST API returning promotional banners using OOP interfaces, abstract inheritance, and the Strategy pattern.

## OOP Architecture

```text
IBanner (interface)
 ├── IHomePageBanner extends IBanner (interface)
 ├── ICreditCardBanner extends IBanner (interface)
 └── Banner implements IBanner (abstract base class)
      ├── HomePageBanner extends Banner implements IHomePageBanner
      └── CreditCardBanner extends Banner implements ICreditCardBanner
```

- **`IBanner`**: Core contract shared by all banners (`id`, `title`, `subtitle`, `imageUrl`, `targetUrl`, `placement`, `priority`, `active`).
- **`IHomePageBanner extends IBanner`**: Homepage-specific fields (`section`, `ctaText`, `autoSlideSeconds`).
- **`ICreditCardBanner extends IBanner`**: Credit-card-specific fields (`cardName`, `cardNetwork`, `rewardSummary`, `annualFee`, `promoCode`).
- **`Banner implements IBanner`**: Abstract base class holding shared state and getters.
- **`IBannerProvider` / `BannerService`**: Strategy pattern dispatching requests by `BannerPlacement` without `if/else` branching.

## API Endpoints

### Homepage Banners
```bash
curl "http://localhost:8080/api/banners?placement=homepage"
```

### Credit Card Banners
```bash
curl "http://localhost:8080/api/banners?placement=creditcard"
```

### All Active Banners
```bash
curl "http://localhost:8080/api/banners"
```

## Running the Project

```bash
mvn spring-boot:run
mvn test
```
