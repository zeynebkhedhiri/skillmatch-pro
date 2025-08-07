package com.skillmatchpro.skillmatchbackend.security;

import com.skillmatchpro.skillmatchbackend.util.JwtUtil;
import com.skillmatchpro.skillmatchbackend.service.UserService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserService userService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");
        String jwt = null;

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            jwt = authHeader.substring(7);

            if (jwtUtil.isTokenValid(jwt)) {
                String userId = jwtUtil.extractUserId(jwt);
                String role = jwtUtil.extractRole(jwt);

                // 🔐 Injecte l'identité et le rôle dans le contexte de sécurité
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        userId,
                        null,
                        List.of(new SimpleGrantedAuthority("ROLE_" + role)
                        )
                );
                SecurityContextHolder.getContext().setAuthentication(authToken);

                // (Optionnel) Mettre aussi dans la requête si besoin ailleurs
                request.setAttribute("userId", userId);
                request.setAttribute("role", role);
            }
        }

        filterChain.doFilter(request, response);
    }

}
