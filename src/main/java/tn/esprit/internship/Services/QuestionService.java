package tn.esprit.internship.Services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tn.esprit.internship.DTO.QuestionDTO;
import tn.esprit.internship.Entities.Question;
import tn.esprit.internship.Entities.User;
import tn.esprit.internship.Repositories.QuestionRepo;
import tn.esprit.internship.Repositories.UserRepo;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
public class QuestionService implements IQuestionService {

    private final QuestionRepo questionRepo;
    private final UserRepo userRepo;

    public QuestionService(QuestionRepo questionRepo, UserRepo userRepo) {
        this.questionRepo = questionRepo;
        this.userRepo = userRepo;
    }

    @Override
    public QuestionDTO createQuestion(QuestionDTO dto) {
        Question question = convertToEntity(dto);
        question.setAskedAt(LocalDateTime.now());

        User user = userRepo.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + dto.getUserId()));
        question.setUser(user);

        return convertToDTO(questionRepo.save(question));
    }

    @Override
    public Optional<QuestionDTO> getQuestionById(Long questionId) {
        return questionRepo.findById(questionId).map(this::convertToDTO);
    }

    @Override
    public List<QuestionDTO> getAllQuestions() {
        return questionRepo.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public QuestionDTO updateQuestion(Long questionId, QuestionDTO dto) {
        return questionRepo.findById(questionId).map(question -> {
            question.setContent(dto.getContent());
            return convertToDTO(questionRepo.save(question));
        }).orElseThrow(() -> new RuntimeException("Question not found with id " + questionId));
    }

    @Override
    public void deleteQuestion(Long questionId) {
        questionRepo.deleteById(questionId);
    }

    // Mapping helpers
    private QuestionDTO convertToDTO(Question question) {
        return new QuestionDTO(
                question.getId(),
                question.getContent(),
                question.getAskedAt(),
                question.getUser() != null ? question.getUser().getId() : null
        );
    }

    private Question convertToEntity(QuestionDTO dto) {
        Question question = new Question();
        question.setId(dto.getId());
        question.setContent(dto.getContent());
        question.setAskedAt(dto.getAskedAt());
        return question;
    }
}
