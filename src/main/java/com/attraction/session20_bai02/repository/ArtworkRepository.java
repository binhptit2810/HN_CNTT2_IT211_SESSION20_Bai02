package com.attraction.session20_bai02.repository;

import com.attraction.session20_bai02.entity.Artwork;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArtworkRepository
        extends JpaRepository<Artwork, Long> {
}