package tn.esprit.internship.Entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Question {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)   // ⚡ lazy loading conseillé pour éviter de charger tout l’objet User
    @JoinColumn(name = "user_id")
    private User user;

    @Column(nullable = false, length = 1000) // longueur max et pas null
    private String content ;

    private LocalDateTime askedAt = LocalDateTime.now(); // auto-set la date quand tu crées la question


    @OneToOne(mappedBy = "question", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Response response;
}
