package com.hristo.spring_under_the_hood.APIExamples.SimpleAPI;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;


@Component
public class ExternalUserClient {

    private final RestClient restClient;

    public ExternalUserClient(RestClient restClient){
        this.restClient = restClient;
    }

    public ExternalUserDTO getUser(Long id){
        return restClient.get().uri("/users/{id}",id).retrieve().body(ExternalUserDTO.class);
    }
}
