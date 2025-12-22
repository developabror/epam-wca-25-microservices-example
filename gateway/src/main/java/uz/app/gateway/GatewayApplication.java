package uz.app.gateway;

import org.springframework.boot.ResourceBanner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayApplication.class, args);
    }

    @Bean
    public RouteLocator getResourceBanner(RouteLocatorBuilder builder) {
        return builder
                .routes()
                .route(predicateSpec ->
                        predicateSpec.path("/seller/**")
                                .uri("lb://seller-management")
                )
                .route(predicateSpec ->
                        predicateSpec.path("/payment/**")
                                .uri("lb://payment")
                )
                .build();
    }
}
