package br.com.fiap.calorias.controller;

import br.com.fiap.calorias.dto.AlimentoCadrastroDTO;
import br.com.fiap.calorias.dto.AlimentoExibicaoDTO;
import br.com.fiap.calorias.service.AlimentoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class AlimentoController {

    @Autowired
    private AlimentoService alimentoService;

    @PostMapping("/alimentos")
    @ResponseStatus(HttpStatus.CREATED)
    public AlimentoExibicaoDTO salvar(
            @Valid @RequestBody AlimentoCadrastroDTO alimento
    ){
        return alimentoService.salvarAlimento(alimento);
    }

    @GetMapping("/alimentos")
    @ResponseStatus(HttpStatus.OK)
    public Page<AlimentoExibicaoDTO> listarTodos(Pageable paginacao){
        return alimentoService.listarTodos(paginacao);
    }

    @GetMapping("/alimentos/{alimentoId}")
    public ResponseEntity<AlimentoExibicaoDTO> buscarPorId(@PathVariable Long alimentoId){
            return ResponseEntity.ok(alimentoService.buscarPorId(alimentoId));
    }

    @DeleteMapping("/alimentos/{alimentoId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long alimentoId){
        alimentoService.excluir(alimentoId);
    }

    @PutMapping("/alimentos")
    public ResponseEntity<AlimentoExibicaoDTO> atualizar(
            @RequestBody AlimentoCadrastroDTO alimentoDTO){
        try{
            AlimentoExibicaoDTO alimentoExibicaoDTO = alimentoService.atualizar(alimentoDTO);
            return ResponseEntity.ok(alimentoExibicaoDTO);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // https://localhost:8080/api/alimentos?nome=abacate
    @RequestMapping(value = "/alimentos", params = "nome")
    public ResponseEntity<AlimentoExibicaoDTO> buscarPorNome(@RequestParam String nome){

        try {
            return ResponseEntity
                    .ok(alimentoService.buscarPorNome(nome));
        } catch (Exception e){
            return ResponseEntity.notFound().build();
        }
    }

    @RequestMapping(value = "/alimentos", params = {"caloriasMinima", "caloriasMaxima"})
    @ResponseStatus(HttpStatus.OK)
    public Page<AlimentoExibicaoDTO> listarAlimentosPorFaixaDeCalorias(
            @RequestParam Double caloriasMinima,
            @RequestParam Double caloriasMaxima,
            Pageable pageable
    ){
        return alimentoService.listarAlimentosPorFaixaDeCalorias(caloriasMinima, caloriasMaxima, pageable);
    }

    @RequestMapping(value = "/alimentos", params = "caloriasMenorQue")
    @ResponseStatus(HttpStatus.OK)
    public Page<AlimentoExibicaoDTO> listarTotalCaloriasMenorQue(
            @RequestParam Double caloriasMenorQue,
            Pageable paginacao
    ){
        return alimentoService.listarTotalCaloriasMenorQue(caloriasMenorQue,paginacao);
    }
}
