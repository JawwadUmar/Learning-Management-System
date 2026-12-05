package com.example.lms.dto.response;

import com.example.lms.dto.UserDTO;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SigninResponse {
  private String jwtToken;
  private UserDTO userDTO;
}
