package com.hristo.spring_under_the_hood.Beans.NoSuchBeanProblem;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

// @Component First fix to set to Component or service (no diff overall) convention is service
// second to use Bean Config and Bean should be used in "Config" file not anything else
// Bean MUST return an object which would be registered from the appcontext
public class NotificationService {



    public void send(){
        System.out.println("Send notify");
    }
}
