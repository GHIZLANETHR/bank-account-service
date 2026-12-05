package org.ghizlane.accountservice.repositories;

import org.ghizlane.accountservice.entities.Compte;
import org.ghizlane.accountservice.enums.TypeCompte;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class CompteRepositoryTest {

    @Autowired
    private CompteRepository compteRepository;

    @Test
    void testSaveCompte() {

        Compte compte = Compte.builder()
                .solde(new BigDecimal("5000"))
                .type(TypeCompte.COURANT)
                .build();

        Compte savedCompte = compteRepository.save(compte);

        assertThat(savedCompte.getId()).isNotNull();
        assertThat(savedCompte.getSolde())
                .isEqualByComparingTo("5000");
        assertThat(savedCompte.getType())
                .isEqualTo(TypeCompte.COURANT);
    }

    @Test
    void testFindAll() {

        compteRepository.save(
                Compte.builder()
                        .solde(new BigDecimal("2000"))
                        .type(TypeCompte.EPARGNE)
                        .build()
        );

        assertThat(compteRepository.findAll())
                .hasSize(1);
    }

    @Test
    void testFindByType() {

        compteRepository.save(
                Compte.builder()
                        .solde(new BigDecimal("3000"))
                        .type(TypeCompte.COURANT)
                        .build()
        );

        var comptes = compteRepository.findByType(TypeCompte.COURANT);

        assertThat(comptes).hasSize(1);
    }

    @Test
    void testDeleteCompte() {

        Compte compte = compteRepository.save(
                Compte.builder()
                        .solde(new BigDecimal("1000"))
                        .type(TypeCompte.COURANT)
                        .build()
        );

        compteRepository.deleteById(compte.getId());

        assertThat(compteRepository.findById(compte.getId()))
                .isEmpty();
    }
}
