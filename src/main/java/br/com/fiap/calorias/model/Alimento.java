package br.com.fiap.calorias.model;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@Table(name = "tbl_alimentos")
@Entity(name = "Alimentos")
public class Alimento {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "SEQ_ALIMENTOS"
    )
    @SequenceGenerator(
            name = "SEQ_ALIMENTOS",
            sequenceName = "SEQ_ALIMENTOS",
            allocationSize = 1
    )
    Long alimentoId;

    String nome;
    String porcao;

    @Column(name = "qtde_proteina")
    Double quantidadeProteina;

    @Column(name = "qtde_carboidrato")
    Double quantidadeCarboidrato;

    @Column(name = "qtde_gordura")
    Double quantidadeGordura;

    @Column(name = "total_calorias")
    Double totalCalorias;

}

