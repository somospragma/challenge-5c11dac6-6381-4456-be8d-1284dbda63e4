package com.fintech.backend.pipeline;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class UnitTest2 {

    @Autowired
    private TokenUtils tokenUtils;

    @Test
    void testValidateToken() {
        Authentication authentication = new UsernamePasswordAuthenticationToken("user", null, AuthorityUtils.createAuthorityList("ROLE_USER"));
        String token = tokenUtils.generateToken(authentication);
        Authentication validatedToken = tokenUtils.validateToken(token);
        assertNotNull(validatedToken);
    }
}