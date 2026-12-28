package com.SeatRush.TicketBookingSystem.config;

import com.SeatRush.TicketBookingSystem.customSecurityFlow.MyOwnUserDetailService;
import com.SeatRush.TicketBookingSystem.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class CustomJwtConfig extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final MyOwnUserDetailService myOwnUserDetailService;

    public CustomJwtConfig(JwtService jwtService, MyOwnUserDetailService myOwnUserDetailService) {
        this.jwtService = jwtService;
        this.myOwnUserDetailService = myOwnUserDetailService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authHeader = request.getHeader("Authorization");

        String token = null;
        String userName = null;

        if(authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7);
            userName = jwtService.extractUserName(token);
        }




        if(userName != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            UserDetails userDetails = myOwnUserDetailService.loadUserByUsername(userName);

            if(jwtService.validateToken(token, userDetails)) {
                UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
                        userDetails,
                        null,
                        userDetails.getAuthorities()
                );


                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
            }


        }

        System.out.println("Request URI: " + request.getRequestURI());
        System.out.println("Authorization header present: " + (authHeader != null));
        System.out.println("Bearer token present: " + (token != null));
        System.out.println("Extracted username: " + userName);
        filterChain.doFilter(request, response);

    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getServletPath();
        return path.equals("/login") || path.equals("/register");
    }
}
