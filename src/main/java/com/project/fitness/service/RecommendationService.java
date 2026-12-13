package com.project.fitness.service;

import com.project.fitness.dto.RecommendationRequest;
import com.project.fitness.dto.RecommendationResponse;
import com.project.fitness.model.Activity;
import com.project.fitness.model.Recommendation;
import com.project.fitness.model.User;
import com.project.fitness.repository.ActivityRepository;
import com.project.fitness.repository.RecommendationRepository;
import com.project.fitness.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecommendationService {
    private final RecommendationRepository recommendationRepository;
    private final ActivityRepository activityRepository;
    private final UserRepository userRepository;

    public RecommendationResponse generateRecommendation(RecommendationRequest recommendationRequest) {
        User user= userRepository.findById(recommendationRequest.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found: " + recommendationRequest.getUserId()));

        Activity activity=activityRepository.findById(recommendationRequest.getActivityId())
                .orElseThrow(()->new RuntimeException("Activity not found: "+recommendationRequest.getActivityId()));

        Recommendation recommendation= Recommendation.builder()
                .user(user)
                .activity(activity)
                .recommendation(recommendationRequest.getRecommendation())
                .improvements(recommendationRequest.getImprovement())
                .suggetions(recommendationRequest.getSuggetion())
                .safety(recommendationRequest.getSafety())
                .build();

        Recommendation savedRecom=recommendationRepository.save(recommendation);
        return mapToResponse(savedRecom);

    }

    private RecommendationResponse mapToResponse(Recommendation savedRecom) {
        RecommendationResponse recomrespond=new RecommendationResponse();
        recomrespond.setId(savedRecom.getId());
        recomrespond.setUserId(savedRecom.getUser().getId());
        recomrespond.setActivityId(savedRecom.getActivity().getId());
        recomrespond.setType(savedRecom.getType());
        recomrespond.setRecommendation(savedRecom.getRecommendation());
        recomrespond.setImprovement(savedRecom.getImprovements());
        recomrespond.setSuggetion(savedRecom.getSuggetions());
        recomrespond.setSafety(savedRecom.getSafety());
        recomrespond.setCreatedAt(savedRecom.getCreatedAt());
        recomrespond.setUpdatedAt(savedRecom.getUpdatedAt());
        return recomrespond;

    }

    public List<RecommendationResponse> getUserRecommendation(String userId) {
  List<Recommendation> userList=recommendationRepository.findByUserId(userId);
  return userList.stream()
          .map(this::mapToResponse)
          .toList();
    }

    public List<RecommendationResponse> getActivityRecommendation(String activityId) {
   List<Recommendation> activityList=recommendationRepository.findByActivityId(activityId);
   return activityList.stream()
           .map(this::mapToResponse)
           .toList();
    }
}
