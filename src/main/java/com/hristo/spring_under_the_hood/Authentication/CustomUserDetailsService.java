package com.hristo.spring_under_the_hood.Authentication;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Override
    public UserDetails loadUserByUsername(String username){
        String repoUserName = "MockName";
        String passwordHashed = "@@@@";
        boolean notFound = false; //test
        if(notFound){
            throw new UsernameNotFoundException("Username not found: " + username);
        }

        //convert to UserDetails
        return org.springframework.security.core.userdetails.User
                .withUsername(repoUserName)
                .password(passwordHashed)
                .authorities("ROLE_USER")
                .build();
    }
}
