
package org.ghizlane.accountservice.services;

import org.ghizlane.accountservice.dtos.CompteRequestDTO;
import org.ghizlane.accountservice.dtos.CompteResponseDTO;

import java.util.List;

public interface CompteService {

    CompteResponseDTO saveCompte(CompteRequestDTO dto);

    List<CompteResponseDTO> getAllComptes();

    CompteResponseDTO getCompteById(String id);

    CompteResponseDTO updateCompte(
            String id,
            CompteRequestDTO dto
    );

    void deleteCompte(String id);
}
