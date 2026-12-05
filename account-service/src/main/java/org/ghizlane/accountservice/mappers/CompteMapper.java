
package org.ghizlane.accountservice.mappers;

import org.ghizlane.accountservice.dtos.CompteRequestDTO;
import org.ghizlane.accountservice.dtos.CompteResponseDTO;
import org.ghizlane.accountservice.entities.Compte;
import org.springframework.stereotype.Component;

@Component
public class CompteMapper {

    // DTO vers Entity
    public Compte toEntity(CompteRequestDTO dto) {

        if (dto == null) {
            return null;
        }

        return Compte.builder()
                .solde(dto.getSolde())
                .type(dto.getType())
                .build();
    }

    // Entity vers DTO
    public CompteResponseDTO toDTO(Compte compte) {

        if (compte == null) {
            return null;
        }

        return CompteResponseDTO.builder()
                .id(compte.getId())
                .dateCreation(compte.getDateCreation())
                .solde(compte.getSolde())
                .type(compte.getType())
                .build();
    }
}
