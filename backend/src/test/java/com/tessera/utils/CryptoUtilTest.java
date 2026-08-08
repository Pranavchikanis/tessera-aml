package com.tessera.utils;

import org.junit.jupiter.api.Test;
import java.nio.charset.StandardCharsets;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class CryptoUtilTest {

    @Test
    void testCalculateSha256() {
        // Known string
        String input = "Hello, World!";
        // Known SHA-256 hash for "Hello, World!"
        String expectedHash = "dffd6021bb2bd5b0af676290809ec3a53191dd81c7f70a4b28688a362182986f";
        
        String actualHash = CryptoUtil.calculateSha256(input.getBytes(StandardCharsets.UTF_8));
        
        assertNotNull(actualHash);
        assertEquals(expectedHash, actualHash);
    }
}
