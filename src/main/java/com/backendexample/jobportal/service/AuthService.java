package com.backendexample.jobportal.service;

import com.backendexample.jobportal.model.Cart;
import com.backendexample.jobportal.model.User;
import com.backendexample.jobportal.repository.CartRepository;
import com.backendexample.jobportal.repository.UserRepository;
import com.backendexample.jobportal.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepo;
    private final CartRepository cartRepo;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil;

    public String register(String name, String email, String password) {
        if (userRepo.existsByEmail(email))
            throw new RuntimeException("Email already in use");

        User user = User.builder()
                .name(name).email(email)
                .password(passwordEncoder.encode(password))
                .role(User.Role.USER).build();
        userRepo.save(user);

        // auto-create cart for user
        cartRepo.save(Cart.builder().user(user).build());

        return jwtUtil.generateToken(email);
    }

    public String login(String email, String password) {
        authManager.authenticate(new UsernamePasswordAuthenticationToken(email, password));
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        return jwtUtil.generateToken(user.getEmail());
    }
}