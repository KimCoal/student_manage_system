package com.korit.spring_boot_mini.security.filter;

import com.korit.spring_boot_mini.entity.User;
import com.korit.spring_boot_mini.repository.UserRepository;
import com.korit.spring_boot_mini.security.jwt.JwtUtils;
import com.korit.spring_boot_mini.security.model.Principal;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter implements Filter {
    private final UserRepository userRepository;
    private final JwtUtils jwtUtils;

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;

        // 해당 메소드가 아니면 다음 필터로 넘긴다
        List<String> methods = List.of("POST", "GET", "PUT", "PATCH", "DELETE");
        if (!methods.contains(request.getMethod())) {
            filterChain.doFilter(servletRequest, servletResponse);
            return;
        }

        String authorization = request.getHeader("Authorization");
        System.out.println("Bearer 토큰 : " + authorization);

        // bearer 형식인지 확인
        if (jwtUtils.isBearer(authorization)) {
            String accessToken = jwtUtils.removeBearer(authorization);
            System.out.println("accessToken" + accessToken);
            try {
                Claims claims = jwtUtils.getClaims(accessToken);
                String id = claims.getId();
                System.out.println("id" + id);
                Integer userId = Integer.parseInt(id);
                Optional<User> foundUser = userRepository.findUserByUserId(userId);
                System.out.println("user" +foundUser.get());
                foundUser.ifPresentOrElse((user -> {
                    Principal principal = Principal.builder()
                            .userId(user.getUserId())
                            .username(user.getUsername())
                            .password(user.getPassword())
                            .userRoles(user.getUserRoles())
                            .build();
                    Authentication authentication = new UsernamePasswordAuthenticationToken(principal, "", principal.getAuthorities());
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }), () -> {
                    throw new AuthenticationServiceException("인증 실패");
                });
            } catch (RuntimeException e) {
                e.printStackTrace();
            }
        }

        filterChain.doFilter(servletRequest, servletResponse);
    }
}
