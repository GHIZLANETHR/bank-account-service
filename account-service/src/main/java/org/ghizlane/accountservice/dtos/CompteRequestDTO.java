
package org.ghizlane.accountservice.dtos;

import org.ghizlane.accountservice.enums.TypeCompte;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompteRequestDTO {

    @NotNull(message = "Le solde est obligatoire")
    @DecimalMin(value = "0.0",
            message = "Le solde doit être positif ou nul")
    private BigDecimal solde;

    @NotNull(message = "Le type du compte est obligatoire")
    private TypeCompte type;
}
