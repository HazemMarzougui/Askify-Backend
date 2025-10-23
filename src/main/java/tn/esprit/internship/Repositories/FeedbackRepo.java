package tn.esprit.internship.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.internship.Entities.Feedback;
import tn.esprit.internship.Entities.User;

public interface FeedbackRepo extends JpaRepository<Feedback, Long> {
}
