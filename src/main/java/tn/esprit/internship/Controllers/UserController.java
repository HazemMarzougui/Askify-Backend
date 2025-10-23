package tn.esprit.internship.Controllers;

import org.springframework.web.bind.annotation.*;
import tn.esprit.internship.DTO.UserDTO;
import tn.esprit.internship.Entities.User;
import tn.esprit.internship.Services.IUserService;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final IUserService userService;

    public UserController(IUserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public UserDTO createUser(@RequestBody UserDTO user) {
        return userService.createUser(user);
    }

    @GetMapping("/{id}")
    public Optional<UserDTO> getUser(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @GetMapping
    public List<UserDTO> getAllUsers() {
        return userService.getAllUsers();
    }

    @PutMapping("/{id}")
    public UserDTO updateUser(@PathVariable Long id, @RequestBody UserDTO user) {
        return userService.updateUser(id, user);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }


    @PatchMapping("/{id}/block")
    public UserDTO blockUser(@PathVariable Long id) {
        return userService.blockUser(id);
    }

    @PatchMapping("/{id}/unblock")
    public UserDTO unblockUser(@PathVariable Long id) {
        return userService.unblockUser(id);
    }

    @PatchMapping("/{id}/status")
    public UserDTO toggleUserStatus(@PathVariable Long id, @RequestBody Map<String, Boolean> body) {
        boolean isActive = body.get("isActive");
        return userService.toggleUserStatus(id, isActive);
    }
}
