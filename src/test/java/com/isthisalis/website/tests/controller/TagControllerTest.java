package com.isthisalis.website.tests.controller;

import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.springframework.test.web.servlet.MockMvc;

import com.isthisalis.website.controller.TagController;
import com.isthisalis.website.dto.TagDTO;
import com.isthisalis.website.service.TagService;

import tools.jackson.databind.ObjectMapper;

@WebMvcTest(TagController.class)
public class TagControllerTest {
    
    @Autowired 
    private MockMvc mockMvc;

    @Autowired 
    private ObjectMapper mapper;

    @MockitoBean 
    TagService service;

    @Test 
    @WithMockUser 
    void getTags_ReturnsJsonList() throws Exception {
        List<TagDTO> tags = List.of(new TagDTO("java"), new TagDTO("spring"));
        when(service.getAllTags()).thenReturn(tags);

        mockMvc.perform(get("/api/tags"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.size()").value(2))
            .andExpect(jsonPath("$[0].name").value("java"));
    }

    @Test
    @WithMockUser
    void createTag_WhenInvalidDto() throws Exception {
        TagDTO invalidTagDto = new TagDTO("");

        mockMvc.perform(post("/api/tags")
            .with(csrf())
            .contentType(MediaType.APPLICATION_JSON)
            .content(mapper.writeValueAsString(invalidTagDto)))
        .andExpect(status().isBadRequest());

        verifyNoInteractions(service);
    }
}
