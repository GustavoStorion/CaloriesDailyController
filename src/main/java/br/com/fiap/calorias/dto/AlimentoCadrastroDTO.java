package br.com.fiap.calorias.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record AlimentoCadrastroDTO(
        Long alimentoId,

        @NotBlank(message = "O nome do alimento é obrigatório!")
        String nome,

        @PositiveOrZero(message = "A porção do alimento é obrigatória!")
        String porcao,

        @NotNull(message = "A quantidade de proteína do alimento é obrigatória!")
        @PositiveOrZero
        Double quantidadeProteina,

        @NotNull(message = "A quantidade de carboidrato do alimento é obrigatória!")
        @PositiveOrZero
        Double quantidadeCarboidrato,

        @NotNull(message = "A quantidade de gordura do alimento é obrigatória!")
        @PositiveOrZero
        Double quantidadeGordura
) {
}
