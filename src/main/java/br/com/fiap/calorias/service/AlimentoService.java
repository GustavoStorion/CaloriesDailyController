package br.com.fiap.calorias.service;

import br.com.fiap.calorias.dto.AlimentoCadrastroDTO;
import br.com.fiap.calorias.dto.AlimentoExibicaoDTO;
import br.com.fiap.calorias.exception.AlimentoNaoEncontradoException;
import br.com.fiap.calorias.model.Alimento;
import br.com.fiap.calorias.repository.AlimentoRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

@Service
public class AlimentoService {

    @Autowired
    private AlimentoRepository alimentoRepository;

    public AlimentoExibicaoDTO salvarAlimento(AlimentoCadrastroDTO alimentoDTO){
        Alimento alimento = new Alimento();
        BeanUtils.copyProperties(alimentoDTO, alimento);

        alimento.setTotalCalorias(
                calcularCalorias(
                        alimento.getQuantidadeProteina(),
                        alimento.getQuantidadeCarboidrato(),
                        alimento.getQuantidadeGordura()
                )
        );
        Alimento alimentoSalvo = alimentoRepository.save(alimento);
        return new AlimentoExibicaoDTO(alimentoSalvo);
    }

    public AlimentoExibicaoDTO buscarPorId(Long id){
        Optional<Alimento> alimentoOptional = alimentoRepository.findById(id);

        if(alimentoOptional.isPresent()){
            return new AlimentoExibicaoDTO(alimentoOptional.get());
        } else {
            throw new AlimentoNaoEncontradoException("Alimento não existe no banco de dados!");
        }
    }

    public Page<AlimentoExibicaoDTO> listarTodos(Pageable paginacao){
        return alimentoRepository
                .findAll(paginacao)
                .map(AlimentoExibicaoDTO::new);
    }

    public void excluir(Long id){
        Optional<Alimento> alimentoOptional = alimentoRepository.findById(id);

            if (alimentoOptional.isPresent()){
                alimentoRepository.delete(alimentoOptional.get());
            } else {
                throw new RuntimeException("Alimento não encontrado!");
            }
    }

    public AlimentoExibicaoDTO atualizar(AlimentoCadrastroDTO alimentoDTO){
        Optional<Alimento> alimentoOptional = alimentoRepository.findById(alimentoDTO.alimentoId());

        if (alimentoOptional.isPresent()){
            Alimento alimento = new Alimento();
            BeanUtils.copyProperties(alimentoDTO, alimento);

            alimento.setTotalCalorias(
                    calcularCalorias(
                            alimento.getQuantidadeProteina(),
                            alimento.getQuantidadeCarboidrato(),
                            alimento.getQuantidadeGordura()
                    )
            );
            return new AlimentoExibicaoDTO(alimentoRepository.save(alimento));
        }
        else {
            throw new AlimentoNaoEncontradoException("Alimento não existe no banco de dados!");
        }
    }

    public AlimentoExibicaoDTO buscarPorNome(String nome){
        Optional<Alimento> alimentoOptional =
                alimentoRepository.buscarPorNome(nome);

        if (alimentoOptional.isPresent()){
            return new AlimentoExibicaoDTO(alimentoOptional.get());
        } else{
            throw new RuntimeException("Alimento não existe no banco de dados");
        }
    }

    public Double calcularCalorias(Double proteinas, Double carboidrato, Double gordura){
            Double calorias = (proteinas * 4) + (carboidrato * 4) + (gordura *9);
            return calorias;
    }

    public Page<AlimentoExibicaoDTO> listarAlimentosPorFaixaDeCalorias(Double caloriaMinima, Double caloriaMaxima, Pageable pageable){
        return alimentoRepository
                .listarAlimentosPorFaixaDeCalorias(caloriaMinima, caloriaMaxima, pageable)
                .map(AlimentoExibicaoDTO::new);
    }

    public Page<AlimentoExibicaoDTO> listarTotalCaloriasMenorQue(Double totalCalorias, Pageable paginacao){
        return alimentoRepository.findByTotalCaloriasLessThan(totalCalorias, paginacao);
    }

}
