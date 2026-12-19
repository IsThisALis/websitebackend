package com.isthisalis.website.dto;

import com.isthisalis.website.entity.Project;

/**
 * Project
 */
public record ProjectDTO(
  String name,
  String description,
  String techStack,
  String url) {
    
  public static ProjectDTO wrap(Project project) {
    return new ProjectDTO(project.getName(), project.getDescription(), project.getTechstack(), project.getUrl());
  }
}
