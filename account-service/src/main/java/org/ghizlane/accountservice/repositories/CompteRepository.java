
package org.ghizlane.accountservice.repositories;

import org.ghizlane.accountservice.entities.Compte;
import org.ghizlane.accountservice.enums.TypeCompte;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CompteRepository
        extends JpaRepository<Compte, String> {

    List<Compte> findByType(TypeCompte type);
}
