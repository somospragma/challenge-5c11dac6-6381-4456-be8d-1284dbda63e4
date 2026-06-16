package com.fintech.backend.pipeline;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
class UnitTest3 {

    @Autowired
    private TokenUtils tokenUtils;

    @Test
    void testInvalidToken() {
        assertThrows(Exception.class, () -> tokenUtils.validateToken("invalid.token"));
    }
}