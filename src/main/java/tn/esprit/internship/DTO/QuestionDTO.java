package tn.esprit.internship.DTO;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import tn.esprit.internship.Repositories.QuestionRepo;

import java.time.LocalDateTime;

@Data
@Getter
@Setter
public class QuestionDTO {
    private Long id;
    private String content;
    private LocalDateTime askedAt;
    private Long userId;
    public QuestionDTO() {}
    public QuestionDTO(Long id, String content, LocalDateTime askedAt, Long userId) {
        this.id = id;
        this.content = content;
        this.askedAt = askedAt;
        this.userId = userId;
    }
}
