package com.example.lms.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.lms.configuration.JwtAuthenticationFilter;
import com.example.lms.configuration.SecurityConfig;
import com.example.lms.dto.request.AddCourseRequest;
import com.example.lms.exception.GlobalExceptionHandler;
import com.example.lms.service.CourseService;
import com.example.lms.service.JwtService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(controllers = CourseController.class)
@Import({SecurityConfig.class, JwtAuthenticationFilter.class, GlobalExceptionHandler.class})
class AdminSecurityTest {

  @Autowired private MockMvc mockMvc;

  @Autowired private ObjectMapper objectMapper;

  @MockitoBean private CourseService courseService;

  @MockitoBean private JwtService jwtService;

  @Test
  void addCourse_withoutToken_shouldReturnForbidden() throws Exception {
    AddCourseRequest request =
        AddCourseRequest.builder()
            .courseName("Java 101")
            .curriculum("Basics")
            .courseLevel("Beginner")
            .build();

    mockMvc
        .perform(
            post("/api/admin/course")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isForbidden());
  }

  @Test
  void addCourse_withStudentToken_shouldReturnForbidden() throws Exception {
    String studentToken = "student.jwt.token";

    when(jwtService.isTokenValid(studentToken)).thenReturn(true);
    when(jwtService.extractValueFromClaims(studentToken, "role")).thenReturn("STUDENT");
    when(jwtService.extractValueFromClaims(studentToken, "user_id")).thenReturn("1");

    AddCourseRequest request =
        AddCourseRequest.builder()
            .courseName("Java 101")
            .curriculum("Basics")
            .courseLevel("Beginner")
            .build();

    mockMvc
        .perform(
            post("/api/admin/course")
                .header("Authorization", "Bearer " + studentToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isForbidden());
  }

  @Test
  void addCourse_withAdminToken_shouldReturnCreated() throws Exception {
    String adminToken = "admin.jwt.token";

    when(jwtService.isTokenValid(adminToken)).thenReturn(true);
    when(jwtService.extractValueFromClaims(adminToken, "role")).thenReturn("ADMIN");
    when(jwtService.extractValueFromClaims(adminToken, "user_id")).thenReturn("1");
    doNothing().when(courseService).addCourse(any(AddCourseRequest.class));

    AddCourseRequest request =
        AddCourseRequest.builder()
            .courseName("Java 101")
            .curriculum("Basics")
            .courseLevel("Beginner")
            .build();

    mockMvc
        .perform(
            post("/api/admin/course")
                .header("Authorization", "Bearer " + adminToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isCreated());
  }
}
