package br.com.hendersonkleber.api_cidades.controller;

import br.com.hendersonkleber.api_cidades.dto.CidadeDTO;
import br.com.hendersonkleber.api_cidades.dto.PaginacaoDTO;
import br.com.hendersonkleber.api_cidades.service.CidadeService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cidades")
public class CidadeController {
    private final CidadeService cidadeService;

    public CidadeController(CidadeService cidadeService) {
        this.cidadeService = cidadeService;
    }

    @GetMapping
    public ResponseEntity<PaginacaoDTO<CidadeDTO>> obterPaginado(
            @RequestParam(defaultValue = "0") @PositiveOrZero int pagina,
            @RequestParam(defaultValue = "10") @Positive @Max(100) int limite
    ) {
        var response = this.cidadeService.obterPaginado(pagina, limite);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CidadeDTO> obterPorId(
            @PathVariable @Positive @NotNull Long id
    ) {
        var response = this.cidadeService.obterPorId(id);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/pesquisar/{pesquisa}")
    public ResponseEntity<List<CidadeDTO>> pesquisar(
            @PathVariable @NotNull @NotBlank String pesquisa
    ) {
        var response = this.cidadeService.pesquisar(pesquisa);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping
    public ResponseEntity<CidadeDTO> inserir(@RequestBody @Valid CidadeDTO body) {
        var response = this.cidadeService.inserirOuAtualizar(body);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping
    public ResponseEntity<CidadeDTO> atualizar(@RequestBody @Valid CidadeDTO body) {
        var response = this.cidadeService.inserirOuAtualizar(body);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable @Positive @NotNull Long id) {
        this.cidadeService.remover(id);

        return ResponseEntity.noContent().build();
    }
}
