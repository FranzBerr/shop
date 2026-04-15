package bcs.com.shop.users.controller;

import bcs.com.shop.TestConfig;
import bcs.com.shop.users.dto.UserRequest;
import bcs.com.shop.users.dto.AddressRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;

import org.springframework.http.MediaType;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Import({
        TestConfig.class,
        UserControllerIT.TestSecurityConfig.class,
        UserControllerIT.WebTestClientConfig.class
})
class UserControllerIT {

    @Autowired
    private WebTestClient webTestClient;

    // ============================================================
    // SECURITY DISABLED FOR TESTS
    // ============================================================
    @TestConfiguration
    static class TestSecurityConfig {

        @Bean
        SecurityFilterChain testFilterChain(HttpSecurity http) throws Exception {
            return http
                    .csrf(csrf -> csrf.disable())
                    .authorizeHttpRequests(auth -> auth.anyRequest().permitAll())
                    .build();
        }
    }

    // ============================================================
    // WEBTESTCLIENT BINDING TO REAL SERVER
    // ============================================================
    @TestConfiguration
    static class WebTestClientConfig {

        @Bean
        WebTestClient webTestClient(@LocalServerPort int port) {
            return WebTestClient.bindToServer()
                    .baseUrl("http://localhost:" + port)
                    .build();
        }
    }

    // ============================================================
    // TESTS
    // ============================================================

    @Test
    void testGetAllUsers() {
        webTestClient.get()
                .uri("/api/v1/users")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$").isArray();
    }

    @Test
    void testCreateUser() {
        UserRequest request = new UserRequest(
                "Max",
                "Mustermann",
                "max@test.com",
                "123456",
                "CUSTOMER",
                new AddressRequest("Street 1", "City", "State", "Germany", "12345")
        );

        webTestClient.post()
                .uri("/api/v1/users")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .exchange()
                .expectStatus().isCreated()
                .expectHeader().exists("Location")
                .expectBody()
                .jsonPath("$.email").isEqualTo("max@test.com");
    }

    @Test
    void testUpdateUser() {
        UserRequest request = new UserRequest(
                "Updated",
                "User",
                "updated@test.com",
                "999999",
                "CUSTOMER",
                new AddressRequest("New Street", "New City", "New State", "99999", "Germany")
        );

        webTestClient.put()
                .uri("/api/v1/users/1")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.email").isEqualTo("updated@test.com");
    }

    @Test
    void testPatchUser() {
        UserRequest request = new UserRequest(
                null,
                null,
                "patched@test.com",
                null,
                null,
                null
        );

        webTestClient.patch()
                .uri("/api/v1/users/1")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.email").isEqualTo("patched@test.com");
    }

    @Test
    void testDeleteUser() {
        webTestClient.delete()
                .uri("/api/v1/users/1")
                .exchange()
                .expectStatus().isNoContent();
    }
}
