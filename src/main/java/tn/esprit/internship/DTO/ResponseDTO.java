package tn.esprit.internship.DTO;

import java.time.LocalDateTime;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class ResponseDTO {
    private Long id;
    private String content;
    private LocalDateTime generatedAt;
    private String source;
    private Long questionId;

    public ResponseDTO() {}
    public ResponseDTO( Long id , String content, LocalDateTime generatedAt, String source, Long questionId) {
        this.id = id;
        this.content = content;
        this.generatedAt = generatedAt;
        this.source = source;
        this.questionId = questionId;
    }
    public ResponseDTO( String content, LocalDateTime generatedAt, String source, Long questionId) {
        this.content = content;
        this.generatedAt = generatedAt;
        this.source = source;
        this.questionId = questionId;
    }


}
