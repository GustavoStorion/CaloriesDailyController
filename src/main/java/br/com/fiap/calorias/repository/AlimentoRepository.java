package br.com.fiap.calorias.repository;

import br.com.fiap.calorias.dto.AlimentoExibicaoDTO;
import br.com.fiap.calorias.model.Alimento;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface AlimentoRepository extends JpaRepository<Alimento, Long> {

    @Query("SELECT a FROM Alimentos a WHERE a.nome = :nome")
    Optional<Alimento> buscarPorNome(@Param("nome") String nome);

    @Query("SELECT a FROM Alimentos a WHERE a.totalCalorias BETWEEN :minimo AND :maximo ORDER BY a.totalCalorias DESC")
    Page<Alimento> listarAlimentosPorFaixaDeCalorias(
            @Param("minimo") Double minimo,
            @Param("maximo") Double maximo,
            Pageable paginacao
    );

    // LISTAR TODOS OS ALIMENTOS ONDE A QUANTIDADE DE CALORIAS SEJA MENOR DO QUE UM VALOR DE REFERÊNCIA
    Page<AlimentoExibicaoDTO> findByTotalCaloriasLessThan(Double caloria, Pageable paginacao);
}
