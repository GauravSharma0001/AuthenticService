package authservice.service;

import authservice.entities.RefreshTokens;
import authservice.entities.Users;
import authservice.repos.RefreshTokenRepo;
import authservice.repos.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
public class RefreshTokenService {

    @Autowired
    RefreshTokenRepo refreshTokenRepo;

    @Autowired
    UserRepo userRepo;

    public RefreshTokens createRefreshToken(String username){
        Users userInfoExtracted = userRepo.findByUsername(username);
        RefreshTokens refreshToken = RefreshTokens.builder()
                .users(userInfoExtracted)
                .token(UUID.randomUUID().toString())
                .expiryDate(Instant.now().plusMillis(6000000))
                .build();
        return refreshTokenRepo.save(refreshToken);
    }

    public Optional<RefreshTokens> findByToken(String token){
        return refreshTokenRepo.findByToken(token);
    }

    public RefreshTokens verifyExpiration(RefreshTokens token){
        if(token.getExpiryDate().compareTo(Instant.now())<0){
            refreshTokenRepo.delete(token);
            throw new RuntimeException(token.getToken() + " Refresh token is expired. Please make a new login..!");
        }
        return token;
    }

}
