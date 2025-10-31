package com.example.demo;

import javax.crypto.SecretKey;
import io.jsonwebtoken.Jwts;
import java.util.Base64;

public class JwtSecretMaker {
    public static void main(String[] args) {
        SecretKey key = Jwts.SIG.HS512.key().build();
        String encodedKey = Base64.getEncoder().encodeToString(key.getEncoded());
        System.out.println("JWT Key = " + encodedKey);
    }
}
