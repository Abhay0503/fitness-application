package com.project.fitness.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.antlr.v4.runtime.Token;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {
private String token;
private UserResponse user;

}
