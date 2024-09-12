//package org.nomis.central.controller;
//
//
//import lombok.RequiredArgsConstructor;
//import org.aspectj.lang.annotation.Before;
//import org.junit.jupiter.api.BeforeAll;
//import org.junit.jupiter.api.Test;
//import org.nomis.central.util.FileUtil;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.http.MediaType;
//import org.springframework.security.test.context.support.WithMockUser;
//import org.springframework.test.context.ActiveProfiles;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.test.web.servlet.ResultActions;
//import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.*;
//
//
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
///**
// * An integration test for a UserControllerIntegrationTest
// * that manages CRUD tasks for a user entity is provided in this example.
// * MockMvc is used in the tests to mimic HTTP requests and validate the answers.
// * For example, the testGetUserByUuid method checks that the status,
// * content type, and JSON structure of the response are correct
// * when a user is retrieved by ID. Other CRUD actions follow similar principles.
// */
//@SpringBootTest
//@AutoConfigureMockMvc
//@RequiredArgsConstructor
//@ActiveProfiles("test")
//public class UserControllerIntegrationTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    public void testGetUserById() throws Exception {
//        // Arrange
//        String userUuid = "64edc476-1731-4501-864b-9b953088e4a9";
//
//        // Act
//        ResultActions result = mockMvc.perform(get("http://localhost:8080/api/v1/users/{userUuid}", userUuid));
//
//        // Assert
//        result.andExpect(status().isOk())
//                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
//                .andExpect(jsonPath("$.data.userUuid").value(userUuid))
//                .andExpect(jsonPath("$.data.firstName").value("John"))
//                .andExpect(jsonPath("$.data.lastName").value("Doe"))
//                .andExpect(jsonPath("$.data.phoneNumber").value("08012345678"))
//                .andExpect(jsonPath("$.message").value("User found"))
//                .andExpect(jsonPath("$.data.email").value("john.doe@nomis-central.org"));
//    }
//
//    @Test
//    @WithMockUser(username = "guest@nomis-central.org", password = "12345")
//    public void testRegister() throws Exception {
//        // Arrange
//        String userJson = FileUtil.readFromFileToString("/user/user_registration.json");
//
//        // Act
//        ResultActions result = mockMvc
//                .perform(post("http://localhost:8080/api/v1/users/register")
//                        .with(csrf()) //without this access will be denied
//                        .contentType(MediaType.APPLICATION_JSON)
//                .content(userJson));
//
//        // Assert
//        result.andExpect(status().isCreated());
////                .andExpect(header().string("Location", "http://localhost:8080/api/v1/users/register"));
//    }
//
//
//    @Test
//    public void testLogin() throws Exception {
//        String userJson = FileUtil.readFromFileToString("/user/login.json");
//
//        this.mockMvc.perform(post("http://localhost:8080/api/v1/authenticate")
//                        .with(csrf()) //without this access will be denied
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(userJson))
//                .andExpect(status().isOk());
//                //.andExpect(header().string("Location", "redirect-url-on-success-login"));
//    }
//
//    @Test
//    public void testUpdateUser() throws Exception {
//        // Arrange
//        String userUuid = "64edc476-1731-4501-864b-9b953088e4a9";
//        String updatedUserJson = FileUtil.readFromFileToString("/user/user_response.json");
//        // Act
//        ResultActions result = mockMvc.perform(put("http://localhost:8080/api/users/{userUuid}", userUuid)
//                .contentType(MediaType.APPLICATION_JSON)
//                .content(updatedUserJson));
//
//        // Assert
//        result.andExpect(status().isOk())
//                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
//                .andExpect(jsonPath("$.data.userUuid").value(userUuid))
//                .andExpect(jsonPath("$.data.firstName").value("John"))
//                .andExpect(jsonPath("$.data.lastName").value("Doe"))
//                .andExpect(jsonPath("$.data.phoneNumber").value("08012345678"))
//                .andExpect(jsonPath("$.message").value("User found"))
//                .andExpect(jsonPath("$.data.email").value("john.doe@nomis-central.org"));
//    }
//
//    @Test
//    public void testDeleteUser() throws Exception {
//        // Arrange
//        String userUuid = "64edc476-1731-4501-864b-9b953088e4a9";
//
//        // Act
//        ResultActions result = mockMvc.perform(delete("/api/users/{userUuid}", userUuid));
//
//        // Assert
//        result.andExpect(status().isOk());
//    }
//
//
//}
