package tn.esprit.internship.Services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tn.esprit.internship.DTO.FeedbackDTO;
import tn.esprit.internship.Entities.Feedback;
import tn.esprit.internship.Entities.Response;
import tn.esprit.internship.Entities.User;
import tn.esprit.internship.Repositories.FeedbackRepo;
import tn.esprit.internship.Repositories.ResponseRepo;
import tn.esprit.internship.Repositories.UserRepo;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
public class FeedbackService implements IFeedbackService {

    private final FeedbackRepo feedbackRepo;
    private final UserRepo userRepo;
    private final ResponseRepo responseRepo;

    public FeedbackService(FeedbackRepo feedbackRepo, UserRepo userRepo, ResponseRepo responseRepo) {
        this.feedbackRepo = feedbackRepo;
        this.userRepo = userRepo;
        this.responseRepo = responseRepo;
    }

    @Override
    public FeedbackDTO createFeedback(FeedbackDTO dto) {
        Feedback feedback = convertToEntity(dto);

        User user = userRepo.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + dto.getUserId()));
        Response response = responseRepo.findById(dto.getResponseId())
                .orElseThrow(() -> new RuntimeException("Response not found with ID: " + dto.getResponseId()));

        feedback.setUser(user);
        feedback.setResponse(response);

        return convertToDTO(feedbackRepo.save(feedback));
    }

    @Override
    public Optional<FeedbackDTO> getFeedbackById(Long feedbackId) {
        return feedbackRepo.findById(feedbackId).map(this::convertToDTO);
    }

    @Override
    public List<FeedbackDTO> getAllFeedbacks() {
        return feedbackRepo.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public FeedbackDTO updateFeedback(Long feedbackId, FeedbackDTO dto) {
        return feedbackRepo.findById(feedbackId).map(feedback -> {
            feedback.setComment(dto.getComment());
            feedback.setIsHelpful(dto.getIsHelpful());
            return convertToDTO(feedbackRepo.save(feedback));
        }).orElseThrow(() -> new RuntimeException("Feedback not found with id " + feedbackId));
    }

    @Override
    public void deleteFeedback(Long feedbackId) {
        feedbackRepo.deleteById(feedbackId);
    }

    // Mapping helpers
    private FeedbackDTO convertToDTO(Feedback feedback) {
        return new FeedbackDTO(
                feedback.getId(),
                feedback.getIsHelpful(),
                feedback.getUser() != null ? feedback.getUser().getId() : null,
                feedback.getComment()
        );
    }

    private Feedback convertToEntity(FeedbackDTO dto) {
        Feedback feedback = new Feedback();
        feedback.setId(dto.getId());
        feedback.setIsHelpful(dto.getIsHelpful());
        feedback.setComment(dto.getComment());
        return feedback;
    }
}
