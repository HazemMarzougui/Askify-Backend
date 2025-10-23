package tn.esprit.internship.Controllers;

import org.springframework.web.bind.annotation.*;
import tn.esprit.internship.DTO.QuestionDTO;
import tn.esprit.internship.Entities.Question;
import tn.esprit.internship.Entities.User;
import tn.esprit.internship.Services.IQuestionService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/questions")
@CrossOrigin(origins = "*")
public class QuestionController {

    private final IQuestionService questionService;

    public QuestionController(IQuestionService questionService) {
        this.questionService = questionService;
    }

    @PostMapping
    public QuestionDTO createQuestion(QuestionDTO question) {
        return questionService.createQuestion(question);
    }

    @GetMapping("/{id}")
    public Optional<QuestionDTO> getQuestion(@PathVariable Long id) {
        return questionService.getQuestionById(id);
    }
    @GetMapping
    public List<QuestionDTO> getAllQuestions() {
        return questionService.getAllQuestions();
    }

    @PutMapping("/{id}")
    public QuestionDTO updateQuestion(@PathVariable Long id, @RequestBody QuestionDTO question) {
        return questionService.updateQuestion(id, question);
    }

    @DeleteMapping("/{id}")
    public void deleteQuestion(@PathVariable Long id) {
        questionService.deleteQuestion(id);
    }
}