package com.carrental.car_rental.Security;

import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import com.carrental.car_rental.Entity.User;
import com.carrental.car_rental.Repository.UserRepository;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter
{
    private final JwtUtils jwtUtils;
    private final UserRepository userRepository;
 
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,FilterChain filterChain) throws ServletException, IOException 
    {
        String token = extractTokenFromRequest(request);
 
        if (StringUtils.hasText(token) && jwtUtils.validateToken(token)) 
        {
            String email = jwtUtils.getEmailFromToken(token);
            User user = userRepository.findByEmail(email).orElse(null);
 
            if (user != null) 
            {
                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                                user,           
                                null,           
                                List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()))
                        );
                authentication.setDetails(
                        new WebAuthenticationDetailsSource().buildDetails(request)
                );
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        }
        filterChain.doFilter(request, response);
    }
 
    private String extractTokenFromRequest(HttpServletRequest request) 
    {
        String bearerToken = request.getHeader("Authorization");
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) 
            {
            return bearerToken.substring(7);
        }
        return null;
    }      
}
