package com.cinema.userservice.keycloak;

import org.keycloak.OAuth2Constants;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.KeycloakBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KeycloakConfig {
    @Bean
    public Keycloak keycloak() {
        return KeycloakBuilder.builder()
                .serverUrl("http://localhost:8080")  // URL Keycloak
                .realm("nhQuan")                     // Realm admin (có thể để master)
                .grantType(OAuth2Constants.CLIENT_CREDENTIALS)
                .clientSecret("Amzb8LHgWDDATP49YYi3F8SkXTaXwVsG")
                .clientId("admin-cli")               // client quản lý user
//                .username("admin")                   // user quản trị
//                .password("admin")                   // pass quản trị
                .build();
    }
}
