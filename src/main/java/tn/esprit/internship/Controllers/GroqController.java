package tn.esprit.internship.Controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.internship.DTO.QuestionDTO;
import tn.esprit.internship.DTO.ResponseDTO;
import tn.esprit.internship.Services.GroqAiService;
import tn.esprit.internship.Services.QnAService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class GroqController {

    private final QnAService qnaService;

    // New endpoint: ask & save
    @PostMapping("/ask-and-save")
    public ResponseDTO askAndSave(@RequestBody QuestionDTO questionDTO) {
        return qnaService.askQuestionAndSaveResponse(questionDTO);
    }

    @GetMapping("/questions")
    public List<QuestionDTO> getAllQuestions() {
        return qnaService.getAllQuestions();
    }

    @GetMapping("/responses")
    public List<ResponseDTO> getAllResponses() {
        return qnaService.getAllResponses();
    }

    @GetMapping("/responses/{questionId}")
    public ResponseDTO getResponseByQuestionId(@PathVariable Long questionId) {
        return qnaService.getResponseByQuestionId(questionId);
    }
}
