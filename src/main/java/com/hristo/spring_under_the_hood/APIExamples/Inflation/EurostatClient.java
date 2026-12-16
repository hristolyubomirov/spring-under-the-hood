package com.hristo.spring_under_the_hood.APIExamples.Inflation;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class EurostatClient {

    private final RestClient restClient;

    public EurostatClient() {
        this.restClient = RestClient.builder()
                .baseUrl("https://ec.europa.eu/eurostat/api/dissemination/statistics/1.0/data")
                .build();
    }

    public String getBulgarianInflation() {
        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/prc_hicp_ainr")
                        .queryParam("freq", "A")
                        .queryParam("unit", "RCH_A_AVG")
                        .queryParam("coicop18", "TOTAL")
                        .queryParam("geo", "BG")
                        .queryParam("lang", "EN")
                        .build())
                .retrieve()
                .body(String.class);
    }
}