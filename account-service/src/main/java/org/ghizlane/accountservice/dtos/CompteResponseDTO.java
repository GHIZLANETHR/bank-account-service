
package org.ghizlane.accountservice.dtos;

import org.ghizlane.accountservice.enums.TypeCompte;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompteResponseDTO {

    private String id;

    private LocalDateTime dateCreation;

    private BigDecimal solde;

    private TypeCompte type;
}
