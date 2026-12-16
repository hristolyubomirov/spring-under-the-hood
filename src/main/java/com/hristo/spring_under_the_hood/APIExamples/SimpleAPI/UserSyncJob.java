package com.hristo.spring_under_the_hood.APIExamples.SimpleAPI;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class UserSyncJob {

    private final ExternalUserClient userClient;

    public UserSyncJob(ExternalUserClient userClient){
        this.userClient = userClient;
    }

    @Scheduled(fixedRate = 3600000)
    public void sync(){

    }
}
