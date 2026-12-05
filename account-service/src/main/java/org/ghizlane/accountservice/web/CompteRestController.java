
package org.ghizlane.accountservice.web;

import org.ghizlane.accountservice.dtos.CompteRequestDTO;
import org.ghizlane.accountservice.dtos.CompteResponseDTO;
import org.ghizlane.accountservice.services.CompteService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comptes")
@RequiredArgsConstructor
public class CompteRestController {

    private final CompteService compteService;

    // Consulter tous les comptes
    @GetMapping
    public List<CompteResponseDTO> getAllComptes() {

        return compteService.getAllComptes();
    }

    // Consulter un compte par ID
    @GetMapping("/{id}")
    public CompteResponseDTO getCompteById(
            @PathVariable String id) {

        return compteService.getCompteById(id);
    }

    // Ajouter un compte
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CompteResponseDTO saveCompte(
            @Valid @RequestBody CompteRequestDTO dto) {

        return compteService.saveCompte(dto);
    }

    // Modifier un compte
    @PutMapping("/{id}")
    public CompteResponseDTO updateCompte(
            @PathVariable String id,
            @Valid @RequestBody CompteRequestDTO dto) {

        return compteService.updateCompte(id, dto);
    }

    // Supprimer un compte
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCompte(@PathVariable String id) {

        compteService.deleteCompte(id);
    }
}
