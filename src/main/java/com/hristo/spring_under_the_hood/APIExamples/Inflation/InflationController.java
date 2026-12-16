package com.hristo.spring_under_the_hood.APIExamples.Inflation;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.Map;



@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/inflation")
public class InflationController {

    private final EurostatService service;

    public InflationController(EurostatService service) {
        this.service = service;
    }

    @GetMapping("/bulgaria")
    public Map<String, Double> getInflation() throws JsonProcessingException {
        return service.getInflation();
    }

    @GetMapping("/bulgaria/{year}")
    public String getInflationPerYear(@PathVariable String year) throws JsonProcessingException {
        return String.format("Inflation from %s to 2026 increased by %.2f%%."
                ,year
                ,service.calculateCumulativeInflation(year,"2026"));


    }
}