package tn.esprit.internship.Services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tn.esprit.internship.DTO.QuestionDTO;
import tn.esprit.internship.DTO.ResponseDTO;
import tn.esprit.internship.Entities.Question;
import tn.esprit.internship.Entities.Response;
import tn.esprit.internship.Repositories.QuestionRepo;
import tn.esprit.internship.Repositories.ResponseRepo;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
public class ResponseService implements IResponseService{

    private final ResponseRepo responseRepo ;
    private final QuestionRepo questionRepo ;

    public ResponseService(ResponseRepo responseRepo, QuestionRepo questionRepo) {
        this.responseRepo = responseRepo;
        this.questionRepo = questionRepo;
    }
    @Override
    public ResponseDTO createResponse(ResponseDTO dto) {
            Response response = new Response();
            response.setContent(dto.getContent());
            response.setGeneratedAt(dto.getGeneratedAt());
            response.setSource(dto.getSource());

        Question question = questionRepo.findById(dto.getQuestionId())
                .orElseThrow(() -> new RuntimeException("Question not found with ID: " + dto.getQuestionId()));
        response.setQuestion(question);

            Response savedResponse = responseRepo.save(response);
            return  convertToDTO(savedResponse);
    }

    @Override
    public Optional<ResponseDTO> getResponseById(Long ResponseId) {
        return responseRepo.findById(ResponseId)
                .map(this::convertToDTO);
    }

    @Override
    public List<ResponseDTO> getAllResponses() {
        return responseRepo.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ResponseDTO updateResponse(Long ResponseId, ResponseDTO dto) {
        Response response = responseRepo.findById(dto.getId())
                .orElseThrow(() -> new RuntimeException("Response not found with ID: " + dto.getId()));

        response.setContent(dto.getContent());
        response.setSource(dto.getSource());
        Question question = questionRepo.findById(dto.getQuestionId())
                .orElseThrow(() -> new RuntimeException("Question not found with ID: " + dto.getQuestionId()));
        response.setQuestion(question);

        return convertToDTO(responseRepo.save(response));
    }

    @Override
    public void deleteResponse(Long ResponseId) {
        responseRepo.deleteById(ResponseId);
    }


    private ResponseDTO convertToDTO(Response response) {
        ResponseDTO dto = new ResponseDTO();
        dto.setId(response.getId());
        dto.setContent(response.getContent());
        dto.setSource(response.getSource());
        dto.setQuestionId(response.getQuestion().getId());
        dto.setGeneratedAt(response.getGeneratedAt());
        return dto;
    }
}
