package com.hbdt.common.security;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JwtTokenProviderTest {

    private JwtTokenProvider provider;
    private UsernamePasswordAuthenticationToken auth;

    @BeforeEach
    void setUp() {
        provider = new JwtTokenProvider(
                "unit-test-secret-key-at-least-256-bits-long-for-hs256-signing",
                900_000L,
                604_800_000L
        );
        UserDetails user = new User(
                "owner01",
                "encoded",
                List.of(new SimpleGrantedAuthority("ROLE_BUSINESS_OWNER"))
        );
        auth = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
    }

    @Test
    void accessTokenIsAcceptedAsAccessAndRejectedAsRefresh() {
        String accessToken = provider.generateAccessToken(auth);

        assertTrue(provider.validateToken(accessToken));
        assertTrue(provider.isAccessToken(accessToken));
        assertFalse(provider.isRefreshToken(accessToken));
        assertEquals("owner01", provider.getUsernameFromToken(accessToken));
    }

    @Test
    void refreshedAccessTokenIsAcceptedAsAccessAndRejectedAsRefresh() {
        String accessToken = provider.generateAccessTokenFromUsername("owner01");

        assertTrue(provider.validateToken(accessToken));
        assertTrue(provider.isAccessToken(accessToken));
        assertFalse(provider.isRefreshToken(accessToken));
    }

    @Test
    void refreshTokenIsAcceptedAsRefreshAndRejectedAsAccess() {
        String refreshToken = provider.generateRefreshToken(auth);

        assertTrue(provider.validateToken(refreshToken));
        assertTrue(provider.isRefreshToken(refreshToken));
        assertFalse(provider.isAccessToken(refreshToken));
    }

    @Test
    void invalidTokenIsRejectedByBothChecks() {
        assertFalse(provider.validateToken("not-a-jwt"));
        assertFalse(provider.isAccessToken("not-a-jwt"));
        assertFalse(provider.isRefreshToken("not-a-jwt"));
    }
}
