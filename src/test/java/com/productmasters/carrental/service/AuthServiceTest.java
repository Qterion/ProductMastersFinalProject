package com.productmasters.carrental.service;

import com.productmasters.carrental.dto.LoginRequest;
import com.productmasters.carrental.dto.RegisterRequest;
import com.productmasters.carrental.integration.IntegrationTestBase;
import com.productmasters.carrental.model.Role;
import com.productmasters.carrental.model.User;
import com.productmasters.carrental.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

@Transactional
class AuthServiceTest extends IntegrationTestBase {

    @Autowired
    private AuthService authService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @BeforeEach
    void setUp() {
        userRepository.deleteAll();
    }

    @Test
    void shouldRegisterUser() {
        RegisterRequest request = new RegisterRequest();
        request.setEmail("newuser@test.com");
        request.setPassword("password123");
        request.setFirstName("New");
        request.setLastName("User");
        request.setPhoneNumber("+7 (999) 111-11-11");

        var response = authService.register(request);

        assertThat(response.getToken()).isNotNull();
        assertThat(response.getUser().getEmail()).isEqualTo("newuser@test.com");
        assertThat(response.getUser().getRole()).isEqualTo(Role.CLIENT);
    }

    @Test
    void shouldNotRegisterDuplicateEmail() {
        RegisterRequest request = new RegisterRequest();
        request.setEmail("duplicate@test.com");
        request.setPassword("password123");
        request.setFirstName("Test");
        request.setLastName("User");
        request.setPhoneNumber("+7 (999) 111-11-11");

        authService.register(request);
        assertThrows(RuntimeException.class, () -> authService.register(request));
    }

    @Test
    void shouldLoginUser() {
        User user = new User();
        user.setEmail("login@test.com");
        user.setPassword(passwordEncoder.encode("password123"));
        user.setFirstName("Login");
        user.setLastName("User");
        user.setPhoneNumber("+7 (999) 111-11-11");
        user.setRole(Role.CLIENT);
        user.setCreatedAt(java.time.LocalDateTime.now());
        user.setUpdatedAt(java.time.LocalDateTime.now());
        userRepository.save(user);

        LoginRequest request = new LoginRequest();
        request.setEmail("login@test.com");
        request.setPassword("password123");

        var response = authService.login(request);

        assertThat(response.getToken()).isNotNull();
        assertThat(response.getUser().getEmail()).isEqualTo("login@test.com");
    }

    @Test
    void shouldNotLoginWithWrongPassword() {
        User user = new User();
        user.setEmail("wrong@test.com");
        user.setPassword(passwordEncoder.encode("password123"));
        user.setFirstName("Wrong");
        user.setLastName("User");
        user.setPhoneNumber("+7 (999) 111-11-11");
        user.setRole(Role.CLIENT);
        user.setCreatedAt(java.time.LocalDateTime.now());
        user.setUpdatedAt(java.time.LocalDateTime.now());
        userRepository.save(user);

        LoginRequest request = new LoginRequest();
        request.setEmail("wrong@test.com");
        request.setPassword("wrongpassword");

        assertThrows(Exception.class, () -> authService.login(request));
    }
}

