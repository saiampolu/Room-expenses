package com.kafka.apigateway.filter;

import com.kafka.apigateway.util.JwtUtil;
import io.jsonwebtoken.Claims;
import lombok.RequiredArgsConstructor;
import org.apache.hc.core5.http.impl.nio.ServerHttp1IOEventHandler;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter implements WebFilter {

    private final JwtUtil jwtUtil;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain){
        String path = exchange.getRequest().getURI().getPath();
        System.out.println(path);
        if(path.startsWith("/auth")){
            return chain.filter(exchange);
        }

        String authHeader = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
        System.out.println(authHeader);
        if(authHeader == null || !authHeader.startsWith("Bearer ")) {
            return unauthorize(exchange);
        }

        String token  = authHeader.substring(7);
        if(!jwtUtil.validateToken(token)){
            return unauthorize(exchange);
        }

        Claims claims = jwtUtil.getClaims(token);

        ServerHttpRequest request = (ServerHttpRequest) exchange.getRequest()
                .mutate()
                .header("X-User",claims.getSubject())
                .header("X-Role",claims.get("role").toString())
                .build();

        Authentication auth = new UsernamePasswordAuthenticationToken(token,null, List.of());
        return chain.filter(exchange.mutate().request(request).build())
                .contextWrite(ReactiveSecurityContextHolder.withAuthentication(auth));
    }

    public Mono<Void> unauthorize(ServerWebExchange exchange){
        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
        return exchange.getResponse().setComplete();
    }
}
