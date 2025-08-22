package org.example.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {
    @Bean
    public RouteLocator gatewayRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
            .route("admisiones_route", r -> r.path("/admisiones/**")
                .filters(f -> f.rewritePath("/admisiones/(?<segment>.*)", "/${segment}"))
                .uri("http://localhost:8080"))
            .route("autenticacion_route", r -> r.path("/autenticacion/**")
                .filters(f -> f.rewritePath("/autenticacion/(?<segment>.*)", "/${segment}"))
                .uri("http://localhost:8081"))
            .route("auth_route", r -> r.path("/auth/**")
                .filters(f -> f.rewritePath("/auth/(?<segment>.*)", "/auth/${segment}"))
                .uri("http://localhost:8081"))
            .route("api_admisiones_route", r -> r.path("/api/**")
                .uri("http://localhost:8080"))
            .build();
    }
}
