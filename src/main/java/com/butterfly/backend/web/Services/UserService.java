package com.butterfly.backend.web.Services;

import com.butterfly.backend.web.Model.UserProfile;
import com.butterfly.backend.web.Repository.UserRepository;
import com.butterfly.backend.web.config.JwtUtil;
import com.butterfly.backend.web.dto.AuthResponse;
import com.butterfly.backend.web.dto.SignupRequest;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;



@Service
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public UserService(
            UserRepository userRepository,
            JwtUtil jwtUtil )
    {
        this.userRepository = userRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
        this.jwtUtil = jwtUtil;
    }

    // -------- Spring Security Authentication --------
    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        UserProfile user = userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found"));

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .authorities("USER")
                .build();
    }



    // ---------------- SIGNUP ----------------

    public AuthResponse signup(SignupRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already in use");
        }

        if (userRepository.existsByUsername(request.getUsername())) {

            throw new IllegalArgumentException("Username already in use");
        }

        UserProfile user = new UserProfile();
        user.setEmail(request.getEmail());
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setPhone_Number(request.getPhone_number());
        UserProfile savedUser = userRepository.save(user);

        String token = jwtUtil.generateToken(savedUser.getUsername());

        return new AuthResponse(token);
    }


}
