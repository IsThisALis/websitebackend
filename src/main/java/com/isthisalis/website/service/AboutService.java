package com.isthisalis.website.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.isthisalis.website.dto.AboutDTO;
import com.isthisalis.website.entity.About;
import com.isthisalis.website.repository.AboutRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class AboutService {
    
    private final AboutRepository repository;

    @Transactional(readOnly = true)
    public AboutDTO getAbout() {
        return AboutDTO.wrap(repository.findById(1L).orElseThrow(
            () -> new ResponseStatusException(HttpStatus.NOT_FOUND))
        );
    }

    public void createAbout(AboutDTO aboutDTO) {
        repository.save(About.wrap(aboutDTO));
    }

    
    public void editAbout(AboutDTO aboutDTO) {
        About about = repository.findById(1L)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND)
        );

        about.setTitle(aboutDTO.title());
        about.setContent(aboutDTO.content());
        about.setTechstack(aboutDTO.techStack());
    }

    public void deleteAbout() {
        repository.deleteById(1L);
    }
}
