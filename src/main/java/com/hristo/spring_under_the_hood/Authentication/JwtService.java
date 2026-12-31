package com.hristo.spring_under_the_hood.Authentication;




import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.KeyLengthException;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;


import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;
import java.util.Date;

@Service
public class JwtService {

@Value("${jwt.secret}")
private String secret;

@Value("${jwt.expiration}")
private long expiration;

    public String generateToken(UserDetails userDetails) throws Exception {
        //Claims
        try{
        JWTClaimsSet claims = new JWTClaimsSet.Builder()
                .subject(userDetails.getUsername())
                .issueTime(new Date())
                .expirationTime(new Date(System.currentTimeMillis()+expiration))
                .build();
        JWSHeader header = new JWSHeader(JWSAlgorithm.HS256);

        SignedJWT signedJWT = new SignedJWT(header, claims);

        signedJWT.sign(new MACSigner(helperMethodgetSigningKey().getEncoded()));

        return signedJWT.serialize();

    } catch (Exception e) {
        throw new RuntimeException("Failed to generate JWT", e);
    }
    }

    private SecretKey helperMethodgetSigningKey(){
        byte[] bytes = Base64.getDecoder().decode(secret);

        if (bytes.length < 32){
            throw new IllegalArgumentException("JWT invalid.");
        }
        return new SecretKeySpec(bytes,"HmacSHA256");
    }
}
