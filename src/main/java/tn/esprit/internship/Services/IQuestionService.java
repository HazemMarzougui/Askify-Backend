package tn.esprit.internship.Services;
import tn.esprit.internship.DTO.QuestionDTO;
import tn.esprit.internship.Entities.Question;
import java.util.List;
import java.util.Optional;

public interface IQuestionService {
    QuestionDTO createQuestion(QuestionDTO question);
    Optional<QuestionDTO> getQuestionById(Long questionId);
    List<QuestionDTO> getAllQuestions();
    QuestionDTO updateQuestion(Long questionId, QuestionDTO questionDetails);
    void deleteQuestion(Long questionId);
}
