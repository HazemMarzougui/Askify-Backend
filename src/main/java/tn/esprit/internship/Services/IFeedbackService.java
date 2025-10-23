package tn.esprit.internship.Services;

import tn.esprit.internship.DTO.FeedbackDTO;
import tn.esprit.internship.Entities.Feedback;

import java.util.List;
import java.util.Optional;

public interface IFeedbackService {
    FeedbackDTO createFeedback(FeedbackDTO feedback);
    Optional<FeedbackDTO> getFeedbackById(Long FeedbackId);
    List<FeedbackDTO> getAllFeedbacks();
    FeedbackDTO updateFeedback(Long FeedbackId, FeedbackDTO FeedbackDetails);
    void deleteFeedback(Long FeedbackId);
}
