package com.isthisalis.website.tests.controller;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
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
    void getAllPosts_returnsJsonList() throws Exception {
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
}
