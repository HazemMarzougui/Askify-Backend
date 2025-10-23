package tn.esprit.internship.Controllers;


import org.springframework.web.bind.annotation.*;
import tn.esprit.internship.DTO.FeedbackDTO;
import tn.esprit.internship.Entities.Feedback;
import tn.esprit.internship.Services.IFeedbackService;
import tn.esprit.internship.Services.IFeedbackService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/feedbacks")
@CrossOrigin(origins = "*")
public class FeedbackController {
    private final IFeedbackService feedbackService;

    public FeedbackController(IFeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    @PostMapping
    public FeedbackDTO createFeedback(FeedbackDTO Feedback) {
        return feedbackService.createFeedback(Feedback);
    }

    @GetMapping("/{id}")
    public Optional<FeedbackDTO> getFeedback(@PathVariable Long id) {
        return feedbackService.getFeedbackById(id);
    }
    @GetMapping
    public List<FeedbackDTO> getAllFeedbacks() {
        return feedbackService.getAllFeedbacks();
    }

    @PutMapping("/{id}")
    public FeedbackDTO updateFeedback(@PathVariable Long id, @RequestBody FeedbackDTO Feedback) {
        return feedbackService.updateFeedback(id, Feedback);
    }

    @DeleteMapping("/{id}")
    public void deleteFeedback(@PathVariable Long id) {
        feedbackService.deleteFeedback(id);
    }
}
