package org.yildirimog.springsec.dto;

public record LoginResponse(
        String accessToken,
        String refreshToken,
        String username,
        String message

)  {
}
