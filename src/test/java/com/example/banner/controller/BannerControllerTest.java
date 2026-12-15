package com.example.banner.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class BannerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void returnsHomepageBannersWhenPlacementIsHomepage() throws Exception {
        mockMvc.perform(get("/api/banners").param("placement", "homepage"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.placement").value("homepage"))
                .andExpect(jsonPath("$.total").value(2))
                .andExpect(jsonPath("$.banners", hasSize(2)))
                .andExpect(jsonPath("$.banners[0].id").value("hp-001"))
                .andExpect(jsonPath("$.banners[0].placement").value("homepage"))
                .andExpect(jsonPath("$.banners[0].section").value("hero-carousel"))
                .andExpect(jsonPath("$.banners[0].ctaText").value("Explore Features"));
    }

    @Test
    void returnsCreditCardBannersWhenPlacementIsCreditcard() throws Exception {
        mockMvc.perform(get("/api/banners").param("placement", "creditcard"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.placement").value("creditcard"))
                .andExpect(jsonPath("$.total").value(2))
                .andExpect(jsonPath("$.banners", hasSize(2)))
                .andExpect(jsonPath("$.banners[0].id").value("cc-001"))
                .andExpect(jsonPath("$.banners[0].placement").value("creditcard"))
                .andExpect(jsonPath("$.banners[0].cardName").value("Platinum Cashback"))
                .andExpect(jsonPath("$.banners[0].cardNetwork").value("VISA"))
                .andExpect(jsonPath("$.banners[0].promoCode").value("PLATINUM5"));
    }

    @Test
    void supportsCaseInsensitivePlacement() throws Exception {
        mockMvc.perform(get("/api/banners").param("placement", "HomePage"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.placement").value("homepage"))
                .andExpect(jsonPath("$.total").value(2));
    }

    @Test
    void returnsAllBannersWhenPlacementIsOmitted() throws Exception {
        mockMvc.perform(get("/api/banners"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.placement").value("all"))
                .andExpect(jsonPath("$.total").value(4))
                .andExpect(jsonPath("$.banners", hasSize(4)));
    }

    @Test
    void returnsBadRequestForUnsupportedPlacement() throws Exception {
        mockMvc.perform(get("/api/banners").param("placement", "sidebar"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("Bad Request"));
    }
}
