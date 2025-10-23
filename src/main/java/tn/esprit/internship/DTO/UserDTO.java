package tn.esprit.internship.DTO;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Data
@Getter
@Setter
public class UserDTO {
    private Long id ;
    private String name ;
    private String email ;
    private String password ;
    private String role ;
    private boolean isActive;
    private LocalDateTime createdAt ;
}
