package tn.esprit.internship.Services;

import tn.esprit.internship.DTO.UserDTO;
import tn.esprit.internship.Entities.User;

import java.util.List;
import java.util.Optional;

public interface IUserService {
    UserDTO createUser(UserDTO user);
    Optional<UserDTO> getUserById(Long userId);
    List<UserDTO> getAllUsers();
    UserDTO updateUser(Long userId, UserDTO userDetails);
    void deleteUser(Long userId);
    UserDTO findUserByEmail(String email);

    UserDTO blockUser(Long id);
    UserDTO unblockUser(Long id);
    UserDTO toggleUserStatus(Long id, boolean isActive);

    public boolean existsByEmail(String email) ;

    //User getLastCreatedUser();
    //void changeUserPassword(User user, String newPassword);
}
