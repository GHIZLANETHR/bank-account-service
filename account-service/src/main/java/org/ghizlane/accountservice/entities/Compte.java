package org.ghizlane.accountservice.entities;

import org.ghizlane.accountservice.enums.TypeCompte;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "comptes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Compte {

    @Id
    private String id;

    private LocalDateTime dateCreation;

    private BigDecimal solde;

    @Enumerated(EnumType.STRING)
    private TypeCompte type;

    @PrePersist
    public void prePersist() {
        if (id == null) {
            id = java.util.UUID.randomUUID().toString();
        }

        if (dateCreation == null) {
            dateCreation = LocalDateTime.now();
        }
    }
}
