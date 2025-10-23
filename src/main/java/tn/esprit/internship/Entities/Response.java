package tn.esprit.internship.Entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Response {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "question_id")
    private Question question;
    @Column(columnDefinition = "TEXT")
    private String content;
    private LocalDateTime generatedAt;
    private String source ;

    @OneToMany(mappedBy = "response", cascade = CascadeType.ALL)
    private List<Feedback> feedbacks;
}
