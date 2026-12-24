package com.isthisalis.website.entity;

import java.time.Instant;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.isthisalis.website.dto.CommentDTO;

import jakarta.persistence.*;
import lombok.*;

/**
 * Comment
 */
@AllArgsConstructor @NoArgsConstructor @Builder @Setter @Getter @Entity @Table(name = "comments")
public class Comment {

  private @Column(name = "id", nullable = false) @GeneratedValue(strategy = GenerationType.IDENTITY) @Id
    Long id;
  private @Column(name = "author", nullable = false) 
    String author;
  private @Column(name = "body", nullable = false)
    String body;
  private @Column(name = "createdat", nullable = false, columnDefinition = "TIMESTAMP WITH TIME ZONE") 
    Instant createdAt;
  private @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "post_id", nullable = false) @JsonIgnore
    Post post;

    public static Comment wrap(CommentDTO commentDTO) {
      return Comment.builder()
        .author(commentDTO.author())
        .body(commentDTO.body())
        .build();
    }
}
