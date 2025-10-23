package tn.esprit.internship.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.internship.Entities.Response;
import tn.esprit.internship.Entities.User;

public interface ResponseRepo extends JpaRepository<Response, Long> {
}
