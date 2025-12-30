package org.yildirimog.springsec.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.yildirimog.springsec.dto.*;
import org.yildirimog.springsec.entity.RefreshToken;
import org.yildirimog.springsec.entity.Role;

import org.yildirimog.springsec.entity.User;
import org.yildirimog.springsec.repository.UserRepository;
import org.yildirimog.springsec.util.JwtUtil;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final RefreshTokenService refreshTokenService;
    public String register(RegisterRequest request){
        if (userRepository.existsUserByUsername(request.username())){
            throw new RuntimeException("User already exist");
        }
        if (userRepository.existsUserByEmail(request.email())){
            throw new RuntimeException("Email is already exist");
        }
        User user = new User();
        user.setUsername(request.username());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setRole(Role.USER);
        userRepository.save(user);
        return "User registered successfully";
    }
    public LoginResponse login(LoginRequest request){
      User user =userRepository.findByUsername(request.username())
                .orElseThrow(()->new RuntimeException("Username or password not found") );
    if (!passwordEncoder.matches(request.password(),user.getPassword())){
        throw new RuntimeException("Invalid username or password");
    }
    String accessToken = jwtUtil.generateToken(user.getUsername());
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(user.getUsername());

    LoginResponse response = new LoginResponse(
            accessToken,refreshToken.getToken(),user.getUsername(),"Successfull"
    );
    return response;
    }
    public Optional<RefrestTokenResponse> response(RefreshTokenRequest request){
        String refreshToken = request.refrestToken();
        return refreshTokenService.findByToken(refreshToken)
                .map(refreshTokenService::verifyRefreshToken)
                .map(RefreshToken::getUser)
                .map(user -> {
                    String accessToken = jwtUtil.generateToken(user.getUsername());
                    RefreshToken newRefreshToken = refreshTokenService.createRefreshToken(user.getUsername());
                    return new RefrestTokenResponse(
                            accessToken,
                            newRefreshToken.getToken(),
                            "Refresh successfull"
                    );
                });
    }

    public String logout(String username){
        User user = userRepository.findByUsername(username).orElseThrow(()-> new RuntimeException("Invalid Username"));
        refreshTokenService.deleteByUserId(user.getId());
        return "Logout successfull";
    }


}
