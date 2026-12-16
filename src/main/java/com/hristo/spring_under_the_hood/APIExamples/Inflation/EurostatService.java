package com.hristo.spring_under_the_hood.APIExamples.Inflation;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.stereotype.Service;


import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;
import java.util.TreeMap;
@Service
public class EurostatService {

    private final EurostatClient eurostatClient;
    private final ObjectMapper objectMapper;

    public EurostatService(
            EurostatClient eurostatClient,
            ObjectMapper objectMapper
    ) {
        this.eurostatClient = eurostatClient;
        this.objectMapper = objectMapper;
    }

    public Map<String, Double> getInflation() throws JsonProcessingException, JsonProcessingException {

        String json = eurostatClient.getBulgarianInflation();

        JsonNode root = objectMapper.readTree(json);

        JsonNode years = root
                .path("dimension")
                .path("time")
                .path("category")
                .path("index");

        JsonNode values = root.path("value");

        Map<String, Double> result = new TreeMap<>();

        years.properties().forEach(entry -> {
            String year = entry.getKey();
            int index = entry.getValue().asInt();

            JsonNode inflationValue = values.get(String.valueOf(index));

            if (inflationValue != null && !inflationValue.isNull()) {
                result.put(year, inflationValue.asDouble());
            }
        });
        result.put("2026",5.64);
        //result.put("2027",4.5);

        return result;
    }






    public double calculateCumulativeInflation(String fromYear, String toYear) throws JsonProcessingException {

        Map<String, Double> data = getInflation();

        int start = Integer.parseInt(fromYear);
        int end = Integer.parseInt(toYear);

        double cumulative = 1.0;

        for (int year = start + 1; year <= end; year++) {

            Double rate = data.get(String.valueOf(year));

            if (rate == null) {
                throw new IllegalArgumentException(
                        "Missing inflation data for " + year
                );
            }

            cumulative *= (1 + rate / 100);
        }

        return (cumulative - 1) * 100;
    }
}