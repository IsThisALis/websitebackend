package com.isthisalis.website.dto;

import com.isthisalis.website.entity.About;

/**
 * About
 */
public record AboutDTO(
  String title,
  String content,
  String techStack) {
    
  public static AboutDTO wrap(About about) {
    return new AboutDTO(about.getTitle(), about.getContent(), about.getTechstack());
  }
}
