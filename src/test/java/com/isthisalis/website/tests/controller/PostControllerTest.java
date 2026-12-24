package com.isthisalis.website.tests.controller;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.isthisalis.website.controller.PostController;
import com.isthisalis.website.dto.PostDTO;
import com.isthisalis.website.service.PostService;

import static org.mockito.Mockito.when;

import tools.jackson.databind.ObjectMapper;

@WebMvcTest(PostController.class)
public class PostControllerTest {
    
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper mapper;

    @MockitoBean
    private PostService service;


    @Test
    @WithMockUser
    void getAllPosts_ReturnsJsonList() throws Exception {
        List<PostDTO> posts = List.of(
            new PostDTO(0, "Some", "one", null, null, null),
            new PostDTO(1, "Not", "true", null, null, null)
        );

        when(service.getAllPosts()).thenReturn(posts);
        mockMvc.perform(get("/api/posts"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.size()").value(2))
            .andExpect(jsonPath("$[0].title").value("Some"));
    }

    @Test
    @WithMockUser
    void getPost_ReturnsJson() throws Exception {
        PostDTO post = new PostDTO(0, "Post", null, null, null, null);

        when(service.getPost(0)).thenReturn(post);

        mockMvc.perform(get("/api/posts/0"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(0))
            .andExpect(jsonPath("$.title").value("Post"));
    }

    @Test
    @WithMockUser
    void createPost_WhenInvalidDto() throws Exception {
        PostDTO invalidDto = new PostDTO(0, "", null, null, null, null);

        mockMvc.perform(post("/api/posts")
            .with(csrf())
            .contentType(MediaType.APPLICATION_JSON)
            .content(mapper.writeValueAsString(invalidDto)))
            .andExpect(status().isBadRequest());
    }
}
