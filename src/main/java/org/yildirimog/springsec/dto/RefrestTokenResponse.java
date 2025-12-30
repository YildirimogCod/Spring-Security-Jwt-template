package org.yildirimog.springsec.dto;

public record RefrestTokenResponse(
        String accessToken,
        String refreshToken,
        String message
) {
}
