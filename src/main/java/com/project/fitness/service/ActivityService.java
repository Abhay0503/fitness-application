package com.project.fitness.service;

import com.project.fitness.dto.ActivityRequest;
import com.project.fitness.dto.ActivityResponse;
import com.project.fitness.dto.UserResponse;
import com.project.fitness.model.Activity;
import com.project.fitness.model.User;
import com.project.fitness.repository.ActivityRepository;
import com.project.fitness.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ActivityService {
    private final ActivityRepository activityRepository;
    private final UserRepository userRepository;


    public ActivityResponse trackActivity(ActivityRequest activityRequest) {
        User user = userRepository.findById(activityRequest.getUserId())
                .orElseThrow(() -> new RuntimeException("Invalid user: " + activityRequest.getUserId()));
//      return  activityRepository.(activityRequest);
    Activity activity=Activity.builder()
            .user(user)
            .type(activityRequest.getType())
            .duration(activityRequest.getDuration())
            .caloriesBurned(activityRequest.getCaloriesBurned())
            .additionalMatrics(activityRequest.getAdditionalMatrics())
            .build();

            Activity savedActivity=activityRepository.save(activity);
        return mapToResponse(savedActivity) ;
    }

    private ActivityResponse mapToResponse(Activity savedActivity){
ActivityResponse response=new ActivityResponse();
response.setId(savedActivity.getId());
response.setUserId(savedActivity.getUser().getId());
response.setType(savedActivity.getType());
response.setDuration(savedActivity.getDuration());
response.setCaloriesBurned(savedActivity.getCaloriesBurned());
response.setAdditionalMatrics(savedActivity.getAdditionalMatrics());
response.setCreatedAt(savedActivity.getCreatedAt());
response.setUpdatedAt(savedActivity.getUpdatedAt());
return response;
    }

    public List<ActivityResponse> getUserActivities(String userId) {
        List<Activity> activityList = activityRepository.findByUserId(userId);
        return activityList.stream()
                .map(this::mapToResponse)
                .toList();
    }
}
