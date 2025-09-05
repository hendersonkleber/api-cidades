package br.com.hendersonkleber.api_cidades.controller;

import br.com.hendersonkleber.api_cidades.dto.PaginacaoDTO;
import br.com.hendersonkleber.api_cidades.dto.PaisDTO;
import br.com.hendersonkleber.api_cidades.service.PaisService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/paises")
public class PaisController {

    private final PaisService paisService;

    public PaisController(PaisService paisService) {
        this.paisService = paisService;
    }

    @GetMapping
    public ResponseEntity<PaginacaoDTO<PaisDTO>> obterPaginado(
            @RequestParam(defaultValue = "0") @PositiveOrZero int pagina,
            @RequestParam(defaultValue = "10") @Positive @Max(100) int limite
    ) {
        var response = this.paisService.obterPaginado(pagina, limite);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaisDTO> obterPorId(
            @PathVariable @Positive @NotNull Long id
    ) {
        var response = this.paisService.obterPorId(id);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/pesquisar/{pesquisa}")
    public ResponseEntity<List<PaisDTO>> pesquisar(
            @PathVariable @NotNull @NotBlank String pesquisa
    ) {
        var response = this.paisService.pesquisar(pesquisa);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping
    public ResponseEntity<PaisDTO> inserir(@RequestBody @Valid PaisDTO body) {
        var response = this.paisService.inserirOuAtualizar(body);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping
    public ResponseEntity<PaisDTO> atualizar(@RequestBody @Valid PaisDTO body) {
        var response = this.paisService.inserirOuAtualizar(body);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable @Positive @NotNull Long id) {
        this.paisService.remover(id);

        return ResponseEntity.noContent().build();
    }

}
