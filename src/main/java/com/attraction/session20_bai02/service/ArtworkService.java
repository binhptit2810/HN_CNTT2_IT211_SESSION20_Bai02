package com.attraction.session20_bai02.service;

import com.attraction.session20_bai02.dto.ArtworkDTO;
import com.attraction.session20_bai02.entity.Artwork;
import com.attraction.session20_bai02.entity.Account;
import com.attraction.session20_bai02.repository.AccountRepository;
import com.attraction.session20_bai02.repository.ArtworkRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ArtworkService {

    private final ArtworkRepository artworkRepository;
    private final AccountRepository accountRepository;

    public List<ArtworkDTO> getArtworks() {

        String username =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();

        Account account =
                accountRepository
                        .findByUsername(username)
                        .orElseThrow();

        boolean isAdmin =
                account.getRoles()
                        .stream()
                        .anyMatch(role ->
                                role.getRoleName()
                                        .equals("ROLE_ADMIN"));

        List<Artwork> artworks =
                artworkRepository.findAll();

        if (isAdmin) {

            return artworks.stream()
                    .map(this::toDTO)
                    .toList();
        }

        return artworks.stream()
                .filter(artwork ->

                        artwork.isPublished()

                                ||

                                artwork.getOwner()
                                        .getId()
                                        .equals(account.getId())
                )
                .map(this::toDTO)
                .toList();
    }

    private ArtworkDTO toDTO(
            Artwork artwork
    ) {

        return ArtworkDTO.builder()
                .id(artwork.getId())
                .title(artwork.getTitle())
                .description(artwork.getDescription())
                .published(artwork.isPublished())
                .ownerName(
                        artwork.getOwner()
                                .getUsername()
                )
                .build();
    }
}