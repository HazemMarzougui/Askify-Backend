package tn.esprit.internship.DTO;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class FeedbackDTO {
    private Long id ;
    private Boolean isHelpful ;
    private Long userId ;
    private String comment ;
    private Long responseId ;

    public FeedbackDTO() {
    }

    public FeedbackDTO(Long id, Boolean isHelpful, Long userId, String comment) {
        this.id = id;
        this.isHelpful = isHelpful;
        this.userId = userId;
        this.comment = comment;
    }
}
