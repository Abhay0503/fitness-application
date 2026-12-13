package com.project.fitness.dto;

import com.project.fitness.model.ActivityType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActivityRequest {
    private String id;
   private String userId;
    private ActivityType type;
    private Map<String, Object> additionalMatrics;
    private Integer duration;
    private Integer caloriesBurned;
}
