package com.english.server;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.FirebaseToken;

import java.io.IOException;

@Slf4j
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final UserDetailsServiceImpl userDetailsService = new UserDetailsServiceImpl();

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        final String authorizationHeader = request.getHeader(HttpHeaders.AUTHORIZATION);

        if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = authorizationHeader.substring(7);
//
//        try {
//            // 🔥 Firebase SDK를 이용한 RS256 검증
//            FirebaseToken decodedToken = FirebaseAuth.getInstance().verifyIdToken(token);
//            String email = decodedToken.getEmail();
//
//            // Firebase 토큰 정보를 기반으로 임시 유저 객체 생성
//            // 실제 서비스 시에는 userDetailsService.loadUserByUsername(email)로 DB 조회를 권장합니다.
//            User tempUser = User.builder()
//                    .loginId(email)
//                    .role(UserRole.STUDENT)
//                    .password("")
//                    .build();
//
//            UserDetailsImpl userDetails = new UserDetailsImpl(tempUser);
//
//            UsernamePasswordAuthenticationToken authenticationToken =
//                    new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
//
//            authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
//            SecurityContextHolder.getContext().setAuthentication(authenticationToken);
//
//        } catch (FirebaseAuthException e) {
//       
//            setErrorResponse(response, HttpServletResponse.SC_UNAUTHORIZED, "유효하지 않은 토큰");
//            return;
//        } catch (Exception e) {
//           
//            setErrorResponse(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "서버 에러");
//            return;
//        }
//        filterChain.doFilter(request, response);

    }

    private void setErrorResponse(HttpServletResponse response, int status, String message) throws IOException {
        response.setStatus(status);
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write("{\"error\": \"" + message + "\", \"status\": " + status + "}");
    }


}