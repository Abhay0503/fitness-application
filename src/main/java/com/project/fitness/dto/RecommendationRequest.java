package com.project.fitness.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecommendationRequest {
   // private String id;
    private String userId;
    private String activityId;
  //  private String type;
    private String recommendation ;
    private List<String> improvement ;
    private List<String> suggetion ;
    private List<String> safety ;
}
