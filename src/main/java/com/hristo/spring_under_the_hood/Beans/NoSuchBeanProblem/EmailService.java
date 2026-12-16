package com.hristo.spring_under_the_hood.Beans.NoSuchBeanProblem;


import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final NotificationService notifyService;

    public EmailService(NotificationService notifyService){
        this.notifyService = notifyService;
    }
    public void sendEmail(){
        notifyService.send();
    }

}
