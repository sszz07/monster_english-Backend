package com.english.server;



import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

/*
 * 토큰 만료 체크
 * 로그인 성공 및 실패 유효성 체크
 * */
@Slf4j
@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secretKey;

    private Key key;

    // 토큰 만료 시간(개발용)
    private final long expireMs = 1000 * 60 * 60 * 10;

    @PostConstruct
    public void init() {
        byte[] keyBytes = secretKey.getBytes(StandardCharsets.UTF_8);
        this.key = Keys.hmacShaKeyFor(keyBytes);
    }

    // 로그인 성공
//    public String createToken(Long userId, String loginId, UserRole role) {
////        Claims claims = Jwts.claims();
////        claims.put("userId", userId);
////        claims.put("loginId", loginId);
////        claims.put("role", role.name());
//
//        return Jwts.builder()
//               
//                .setIssuedAt(new Date(System.currentTimeMillis()))
//                .setExpiration(new Date(System.currentTimeMillis() + expireMs))
//                .signWith(key, SignatureAlgorithm.HS256)
//                .compact();
//    }

    // 정보 추출
//    private Claims extractClaims(String token) {
//        return Jwts.builder()
//                .setSigningKey(key)
//                .build()
//                .parseClaimsJws(token)
//                .getBody();
//    }

    // userId 추출
//    public Long getUserIdFromToken(String token) {
//        try {
//            return extractClaims(token).get("userId", Long.class);
//        } catch (Exception e) {
//          
//            return null;
//        }
//    }

    // loginId 추출
//    public String getLoginIdFromToken(String token) {
//
//        try {
//            return extractClaims(token).get("loginId", String.class);
//        } catch (Exception e) {
//           
//            return null;
//        }
//    }

    // role 추출
//    public String getRoleFromToken(String token) {
//        try {
//            return extractClaims(token).get("role", String.class);
//        } catch (Exception e) {
//           
//            return null;
//        }
//    }

    // 토큰 만료 체크
//    public boolean isTokenExpired(String token) {
//        return extractClaims(token).getExpiration().before(new Date());
//    }

    // 토큰 유효성 체크
}