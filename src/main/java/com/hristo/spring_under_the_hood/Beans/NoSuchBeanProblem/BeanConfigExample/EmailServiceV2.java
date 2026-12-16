package com.hristo.spring_under_the_hood.Beans.NoSuchBeanProblem.BeanConfigExample;

import org.springframework.stereotype.Service;

@Service
public class EmailServiceV2 {
    private final NotificationServiceV2 nfServ;

    public EmailServiceV2(NotificationServiceV2 nfServ){
        this.nfServ = nfServ;
    }


}
