package com.hristo.spring_under_the_hood.SimpleAPI;

public record ExternalUserDTO(
        Long id,
        String name,
        String username,
        String email
) {}

