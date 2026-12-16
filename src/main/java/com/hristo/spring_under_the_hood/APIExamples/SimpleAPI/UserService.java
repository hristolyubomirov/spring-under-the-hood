package com.hristo.spring_under_the_hood.APIExamples.SimpleAPI;

import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final ExternalUserClient userClient;

    public UserService(ExternalUserClient userClient){
        this.userClient = userClient;
    }

    public ExternalUserDTO getExternalUser(Long id){
        return userClient.getUser(id);
    }
}
