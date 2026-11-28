package com.learning2.library.config;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component 
public class JwtUtil {
    private SecretKey key = Keys.hmacShaKeyFor("충분히길고랜덤한비밀문자열입네다.".getBytes());
    // private final String LOGINTYPE_LOCAL = "LOCAL";
    private final String USERTYPE_MEMBER = "MEMBER";
    private final String USERTYPE_LIBRARIAN = "LIBRARIAN";
    private final long expireTime = 1000 * 60 * 60;

    // 1. 토큰 발행
    public String GenerateMemberToken(String accountName) {
        return Jwts.builder()
            .subject(accountName) // 유저 연결 정보
            .claim("userType", USERTYPE_MEMBER) 
            .issuedAt(new Date())
            .expiration(new Date(System.currentTimeMillis() + expireTime)) // 1시간 후 만료
            .signWith(key) // 서명 (여기서 자동으로 처리됨)
            .compact();
    }

    public String GenerateLibrarianToken(String accountName) {
        return Jwts.builder()
            .subject(accountName) // 유저 연결 정보
            .claim("userType", USERTYPE_LIBRARIAN) // "LOCAL" 또는 "OAUTH"
            .issuedAt(new Date())
            .expiration(new Date(System.currentTimeMillis() + expireTime)) // 1시간 후 만료
            .signWith(key) // 서명 (여기서 자동으로 처리됨)
            .compact();
    }

    // 2. 토큰에서 "누구 것인지" 꺼내기
    public String extractAccountName(String token) {
        return Jwts.parser()
            .verifyWith(key)
            .build()
            .parseSignedClaims(token)
            .getPayload()
            .getSubject();
    }

    // 3. 토큰이 유효한지(서명 맞고, 만료 안 됐는지) 확인
    public boolean isTokenValid(String token) {
        try {
            Jwts.parser().verifyWith(key).build().parseSignedClaims(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // 토큰에서 유저타입 꺼내기 (CUSTOMER, EMPLOYEE)
    public String extractUserType(String token) {
        return Jwts.parser()
            .verifyWith(key)
            .build()
            .parseSignedClaims(token)
            .getPayload()
            .get("userType", String.class);
    }

}
