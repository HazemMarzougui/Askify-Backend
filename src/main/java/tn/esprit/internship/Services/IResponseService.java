package tn.esprit.internship.Services;

import tn.esprit.internship.DTO.ResponseDTO;
import tn.esprit.internship.Entities.Response;

import java.util.List;
import java.util.Optional;

public interface IResponseService {
    ResponseDTO createResponse(ResponseDTO Response);
    Optional<ResponseDTO> getResponseById(Long ResponseId);
    List<ResponseDTO> getAllResponses();
    ResponseDTO updateResponse(Long ResponseId, ResponseDTO ResponseDetails);
    void deleteResponse(Long ResponseId);
}
