package tn.esprit.internship.Services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import tn.esprit.internship.DTO.UserDTO;
import tn.esprit.internship.Entities.User;
import tn.esprit.internship.Repositories.UserRepo;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
public class UserService implements IUserService {

    private final UserRepo userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    public UserService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public UserDTO createUser(UserDTO dto) {
        User user = convertToEntity(dto);
        user.setPassword(passwordEncoder.encode(user.getPassword())); // encode pwd
        user.setCreatedAt(LocalDateTime.now());

        return convertToDTO(userRepo.save(user));
    }

    @Override
    public Optional<UserDTO> getUserById(Long userId) {
        return userRepo.findById(userId).map(this::convertToDTO);
    }

    @Override
    public List<UserDTO> getAllUsers() {
        return userRepo.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UserDTO updateUser(Long userId, UserDTO dto) {
        return userRepo.findById(userId).map(user -> {
            user.setName(dto.getName());
            user.setEmail(dto.getEmail());
            user.setPassword(passwordEncoder.encode(dto.getPassword()));
            user.setRole(dto.getRole());
            // ✅ Add this line to make sure we update active status
            user.setActive(dto.isActive());
            return convertToDTO(userRepo.save(user));
        }).orElseThrow(() -> new RuntimeException("User not found with id " + userId));
    }

    @Override
    public void deleteUser(Long userId) {
        userRepo.deleteById(userId);
    }

    @Override
    public UserDTO findUserByEmail(String email) {
        User user = userRepo.findByEmail(email);
        return user != null ? convertToDTO(user) : null;
    }

    @Override
    public boolean existsByEmail(String email) {
        return userRepo.existsByEmail(email);
    }

    public UserDTO blockUser(Long id) {
        User user = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id " + id));

        user.setActive(false);
        userRepo.save(user);
        return convertToDTO(user);
    }

    public UserDTO unblockUser(Long id) {
        User user = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id " + id));

        user.setActive(true);
        userRepo.save(user);
        return convertToDTO(user);
    }

    public UserDTO toggleUserStatus(Long id, boolean isActive) {
        User user = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id " + id));

        user.setActive(isActive);
        userRepo.save(user);
        return convertToDTO(user);
    }

    // DTO <-> Entity mapping
    private UserDTO convertToDTO(User user) {
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setPassword(user.getPassword());
        dto.setRole(user.getRole());
        dto.setActive(user.isActive());
        dto.setCreatedAt(user.getCreatedAt());
        return dto;
    }

    private User convertToEntity(UserDTO dto) {
        User user = new User();
        user.setId(dto.getId());
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setRole(dto.getRole());
        user.setActive(dto.isActive());
        user.setCreatedAt(dto.getCreatedAt());
        return user;
    }


}
