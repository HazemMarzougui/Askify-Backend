package tn.esprit.internship.Controllers;

import org.springframework.web.bind.annotation.*;
import tn.esprit.internship.DTO.ResponseDTO;
import tn.esprit.internship.Entities.Response;
import tn.esprit.internship.Services.IResponseService;
import tn.esprit.internship.Services.IResponseService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/responses")
@CrossOrigin(origins = "*")
public class ResponseController {
    private final IResponseService responseService;

    public ResponseController(IResponseService responseService) {
        this.responseService = responseService;
    }

    @PostMapping
    public ResponseDTO createResponse(ResponseDTO Response) {
        return responseService.createResponse(Response);
    }

    @GetMapping("/{id}")
    public Optional<ResponseDTO> getResponse(@PathVariable Long id) {
        return responseService.getResponseById(id);
    }
    @GetMapping
    public List<ResponseDTO> getAllResponses() {
        return responseService.getAllResponses();
    }

    @PutMapping("/{id}")
    public ResponseDTO updateResponse(@PathVariable Long id, @RequestBody ResponseDTO Response) {
        return responseService.updateResponse(id, Response);
    }

    @DeleteMapping("/{id}")
    public void deleteResponse(@PathVariable Long id) {
        responseService.deleteResponse(id);
    }
}
