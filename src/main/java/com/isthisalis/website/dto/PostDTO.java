package com.isthisalis.website.dto;

import java.time.Instant;
import java.util.Set;

import com.isthisalis.website.entity.Post;

import jakarta.validation.constraints.NotBlank;

/**
 * Post
 */
public record PostDTO( 
  long id,
  @NotBlank(message = "Title can't be blank") String title,
  String content,
  String image,
  Instant date,
  Set<TagDTO> tag) {

  public static PostDTO wrap(Post post) {
        return new PostDTO(post.getId(), post.getTitle(), 
            post.getContent(), post.getImage(), post.getCreatedAt(),
            Set.copyOf(post.getTags().stream().map(TagDTO::wrap).toList())
        );
    }
}
