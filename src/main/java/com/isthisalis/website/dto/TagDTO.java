package com.isthisalis.website.dto;

import com.isthisalis.website.entity.Tag;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

public record TagDTO(@Getter @NotBlank(message = "Tag name should not be blank!") String name) {
    
    public static TagDTO wrap(Tag tag) {
        return new TagDTO(tag.getName());
    }
}
