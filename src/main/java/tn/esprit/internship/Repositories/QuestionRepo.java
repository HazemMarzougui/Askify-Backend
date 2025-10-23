package tn.esprit.internship.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.internship.Entities.Question;
import tn.esprit.internship.Entities.User;

public interface QuestionRepo extends JpaRepository<Question, Long> {
}
