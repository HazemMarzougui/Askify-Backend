package tn.esprit.internship.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.internship.DTO.QuestionDTO;
import tn.esprit.internship.DTO.ResponseDTO;
import tn.esprit.internship.Entities.Question;
import tn.esprit.internship.Entities.Response;
import tn.esprit.internship.Entities.User;
import tn.esprit.internship.Repositories.QuestionRepo;
import tn.esprit.internship.Repositories.ResponseRepo;
import tn.esprit.internship.Repositories.UserRepo;

import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class QnAService {

    private final QuestionService questionService ;
    private final ResponseService responseService ;
    private final GroqAiService groqAiService;


    /// repositories
    private final QuestionRepo questionRepository;
    private final ResponseRepo responseRepository;
    private final UserRepo userRepository;


    public ResponseDTO askQuestionAndSaveResponse(QuestionDTO dto)
    {

        QuestionDTO savedQuestion = questionService.createQuestion(dto);

        String aiResponse = groqAiService.chat(
                List.of(
                        Map.of("role", "system", "content", "You are a helpful assistant for international mobility questions."),
                        Map.of("role", "user", "content", savedQuestion.getContent())
                ),
                "llama-3.3-70b-versatile"
        );

        //String shortAnswer = aiResponse.length() > 300 ? aiResponse.substring(0, 300) + "..." : aiResponse; ///
        ResponseDTO responseDTO = new ResponseDTO();
           responseDTO.setContent(aiResponse); /// we need the full response and limit the response from the groq side
           responseDTO.setGeneratedAt(LocalDateTime.now());
           responseDTO.setSource("groq-ai");
           responseDTO.setQuestionId(savedQuestion.getId());

           return responseService.createResponse(responseDTO);
    }

    /*
    @Transactional
    public ResponseDTO askQuestionAndSaveResponse(QuestionDTO questionDTO) {
        // 1. Fetch the user
        User user = userRepository.findById(questionDTO.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + questionDTO.getUserId()));

        // 2. Save the question
        Question question = new Question();
        question.setContent(questionDTO.getContent());
        question.setUser(user);
        question.setAskedAt(java.time.LocalDateTime.now()); // ⬅️ important
        Question savedQuestion = questionRepository.save(question);

        // 3. Call Groq API
        var messages = List.of(
                Map.of("role", "system", "content", "You are a helpful assistant for international mobility questions."),
                Map.of("role", "user", "content", questionDTO.getContent())
        );

        String aiResponse = groqAiService.chat(messages, "llama-3.3-70b-versatile");
        String shortAnswer = aiResponse.length() > 300 ? aiResponse.substring(0, 300) + "..." : aiResponse;

        // 4. Save the response
        Response response = new Response();
        response.setContent(aiResponse);
        response.setSource("groq-ai");
        response.setGeneratedAt(java.time.LocalDateTime.now()); // ⬅️ important
        response.setQuestion(savedQuestion);

        Response savedResponse = responseRepository.save(response);

        // 5. Return DTO
        return convertToResponseDTO(savedResponse);
    }
     */

    public List<QuestionDTO> getAllQuestions() {
        return questionRepository.findAll().stream()
                .map(this::convertToQuestionDTO)
                .toList();
    }

    public List<ResponseDTO> getAllResponses() {
        return responseRepository.findAll().stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    public ResponseDTO getResponseByQuestionId(Long questionId) {
        Response response = responseRepository.findById(questionId)
                .orElseThrow(() -> new RuntimeException("Response not found for question id: " + questionId));
        return convertToResponseDTO(response);
    }

    private QuestionDTO convertToQuestionDTO(Question question) {
        return new QuestionDTO(
                question.getId(),
                question.getContent(),
                question.getAskedAt(),
                question.getUser().getId()
        );
    }

    private ResponseDTO convertToResponseDTO(Response response) {
        return new ResponseDTO(
                response.getId(),
                response.getContent(),
                response.getGeneratedAt(),
                response.getSource(),
                response.getQuestion().getId()
        );
    }
}