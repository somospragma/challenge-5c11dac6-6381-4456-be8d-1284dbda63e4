package com.fintech.backend.pipeline;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.AuthorityUtils;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class UnitTest1 {

    @Autowired
    private TokenUtils tokenUtils;

    @Test
    void testGenerateToken() {
        Authentication authentication = new UsernamePasswordAuthenticationToken("user", null, AuthorityUtils.createAuthorityList("ROLE_USER"));
        String token = tokenUtils.generateToken(authentication);
        assertEquals(token.startsWith("eyJhbGciOiJIUzUxMiJ9"), true);
    }
}