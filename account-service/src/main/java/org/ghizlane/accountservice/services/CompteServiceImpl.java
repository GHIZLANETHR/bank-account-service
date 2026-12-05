
package org.ghizlane.accountservice.services;

import org.ghizlane.accountservice.dtos.CompteRequestDTO;
import org.ghizlane.accountservice.dtos.CompteResponseDTO;
import org.ghizlane.accountservice.entities.Compte;
import org.ghizlane.accountservice.mappers.CompteMapper;
import org.ghizlane.accountservice.repositories.CompteRepository;

import jakarta.persistence.EntityNotFoundException;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CompteServiceImpl implements CompteService {

    private final CompteRepository compteRepository;
    private final CompteMapper compteMapper;

    @Override
    public CompteResponseDTO saveCompte(CompteRequestDTO dto) {

        Compte compte = compteMapper.toEntity(dto);

        Compte savedCompte = compteRepository.save(compte);

        return compteMapper.toDTO(savedCompte);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CompteResponseDTO> getAllComptes() {

        return compteRepository.findAll()
                .stream()
                .map(compteMapper::toDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CompteResponseDTO getCompteById(String id) {

        Compte compte = compteRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Compte introuvable : " + id
                        )
                );

        return compteMapper.toDTO(compte);
    }

    @Override
    public CompteResponseDTO updateCompte(
            String id,
            CompteRequestDTO dto) {

        Compte compte = compteRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Compte introuvable : " + id
                        )
                );

        compte.setSolde(dto.getSolde());
        compte.setType(dto.getType());

        Compte updatedCompte = compteRepository.save(compte);

        return compteMapper.toDTO(updatedCompte);
    }

    @Override
    public void deleteCompte(String id) {

        if (!compteRepository.existsById(id)) {
            throw new EntityNotFoundException(
                    "Compte introuvable : " + id
            );
        }

        compteRepository.deleteById(id);
    }
}
