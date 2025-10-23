package tn.esprit.internship.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import tn.esprit.internship.DTO.UserDTO;
import tn.esprit.internship.Entities.User;
import tn.esprit.internship.Repositories.UserRepo;
import tn.esprit.internship.Security.JwtUtil;

import java.time.LocalDateTime;

@Service
public class AuthService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserDetailsService userDetailsService;


    @Autowired
    private JwtUtil jwtUtil;

    public UserDTO register(UserDTO dto) {
        if (userRepo.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email already in use");
        }
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(dto.getRole() != null ? dto.getRole() : "USER");
        user.setCreatedAt(LocalDateTime.now());
        return convertToDTO(userRepo.save(user));
    }

    public String login(String email, String password) {
        try {
            User user = userRepo.findByEmail(email);
            if (user == null) {
                throw new RuntimeException("User not found");
            }
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(email, password)
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);

            String authenticatedEmail = authentication.getName();
            User authenticatedUser  = userRepo.findByEmail(authenticatedEmail);
            System.out.println("Authenticated user: " + authenticatedUser.getEmail());

            return jwtUtil.generateToken(authenticatedUser);
        } catch (Exception e) {
              System.out.println("Authentication error: " + e.getMessage());
              e.printStackTrace();
             throw new RuntimeException("Invalid email or password");
         }
    }
    public boolean validateToken(String token) {
        try {
            String email = jwtUtil.extractUsername(token);
            User user = userRepo.findByEmail(email);
            return jwtUtil.validateToken(token, user);
        } catch (Exception e) {
            return false;
        }
    }

    // In AuthService.java
    public String refreshToken(String oldToken) {
        String username = jwtUtil.extractUsername(oldToken);
        UserDetails userDetails = userDetailsService.loadUserByUsername(username);

        if (!jwtUtil.validateToken(oldToken,userDetails)) {
            throw new RuntimeException("Invalid token");
        }


        if (!jwtUtil.validateToken(oldToken, userDetails)) {
            throw new RuntimeException("Token validation failed");
        }

        return jwtUtil.generateToken(userDetails);
    }

    private UserDTO convertToDTO(User user) {
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setPassword(user.getPassword());
        dto.setRole(user.getRole());
        dto.setCreatedAt(user.getCreatedAt());
        return dto;
    }


}
