package org.yildirimog.springsec.service;

import lombok.RequiredArgsConstructor;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.yildirimog.springsec.entity.RefreshToken;
import org.yildirimog.springsec.entity.User;
import org.yildirimog.springsec.repository.RefreshTokenRepository;
import org.yildirimog.springsec.repository.UserRepository;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {
    private final RefreshTokenRepository repository;
    private final UserRepository userRepository;

    @Value("${jwt.refresh-token-expiration}")
    private long refreshTokenExpiration;

    public RefreshToken createRefreshToken(String username){
        User user = userRepository.findByUsername(username)
                .orElseThrow(()->new RuntimeException("User not found"));
        RefreshToken refreshToken = RefreshToken.builder()
                .user(user)
                .token(UUID.randomUUID().toString())
                .expiryDate(Instant.now().plusMillis(refreshTokenExpiration))
                .createdAt(Instant.now())
                .build();
        return repository.save(refreshToken);
    }

    public RefreshToken verifyRefreshToken(RefreshToken token){
        if (token.getExpiryDate().isBefore(Instant.now())){
            repository.delete(token);
            throw new RuntimeException("Token is expired, Please login again");
        }
        return token;
    }
    public Optional<RefreshToken> findByToken(String token){
      return repository.findByToken(token);
    }
    @Transactional
    public void deleteByUserId(Long userId){
        User user = userRepository.findById(userId).orElseThrow(()->new RuntimeException("User not found"));
        repository.deleteByUser(user);
    }
}
