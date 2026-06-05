package com.attraction.session20_bai02.controller;

import com.attraction.session20_bai02.dto.ArtworkDTO;
import com.attraction.session20_bai02.service.ArtworkService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gallery/artworks")
@RequiredArgsConstructor
public class ArtworkController {

    private final ArtworkService artworkService;

    @GetMapping
    public List<ArtworkDTO> getArtworks() {

        return artworkService.getArtworks();
    }
}