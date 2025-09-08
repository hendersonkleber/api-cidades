package br.com.hendersonkleber.api_cidades.controller;

import br.com.hendersonkleber.api_cidades.dto.CidadeDTO;
import br.com.hendersonkleber.api_cidades.dto.ExceptionDTO;
import br.com.hendersonkleber.api_cidades.dto.PaginacaoDTO;
import br.com.hendersonkleber.api_cidades.service.CidadeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cidades")
@Tag(name= "Cidades", description = "Endpoints para gerenciar cidades")
public class CidadeController {
    private final CidadeService cidadeService;

    public CidadeController(CidadeService cidadeService) {
        this.cidadeService = cidadeService;
    }

    @GetMapping
    @Operation(
            summary = "Obter cidades paginado",
            description = "Obter cidades paginado",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "success",
                            content = {
                                    @Content(
                                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                                            schema = @Schema(implementation = PaginacaoDTO.class)
                                    )
                            }
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Bad request",
                            content = {
                                    @Content(schema = @Schema(implementation = ExceptionDTO.class))
                            }
                    ),
                    @ApiResponse(
                            responseCode = "401",
                            description = "Unauthorized",
                            content = {
                                    @Content(schema = @Schema(implementation = ExceptionDTO.class))
                            }
                    ),
                    @ApiResponse(
                            responseCode = "403",
                            description = "Forbidden",
                            content = {
                                    @Content(schema = @Schema(implementation = ExceptionDTO.class))
                            }
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Not found",
                            content = {
                                    @Content(schema = @Schema(implementation = ExceptionDTO.class))
                            }
                    ),
                    @ApiResponse(
                            responseCode = "500",
                            description = "Internal server error",
                            content = {
                                    @Content(schema = @Schema(implementation = ExceptionDTO.class))
                            }
                    ),
            }
    )
    public ResponseEntity<PaginacaoDTO<CidadeDTO>> obterPaginado(
            @RequestParam(defaultValue = "0") @PositiveOrZero int pagina,
            @RequestParam(defaultValue = "10") @Positive @Max(100) int limite
    ) {
        var response = this.cidadeService.obterPaginado(pagina, limite);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Obter cidade por ID",
            description = "Obter cidade por ID",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "success",
                            content = {
                                    @Content(
                                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                                            schema = @Schema(implementation = CidadeDTO.class)
                                    )
                            }
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Bad request",
                            content = {
                                    @Content(schema = @Schema(implementation = ExceptionDTO.class))
                            }
                    ),
                    @ApiResponse(
                            responseCode = "401",
                            description = "Unauthorized",
                            content = {
                                    @Content(schema = @Schema(implementation = ExceptionDTO.class))
                            }
                    ),
                    @ApiResponse(
                            responseCode = "403",
                            description = "Forbidden",
                            content = {
                                    @Content(schema = @Schema(implementation = ExceptionDTO.class))
                            }
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Not found",
                            content = {
                                    @Content(schema = @Schema(implementation = ExceptionDTO.class))
                            }
                    ),
                    @ApiResponse(
                            responseCode = "500",
                            description = "Internal server error",
                            content = {
                                    @Content(schema = @Schema(implementation = ExceptionDTO.class))
                            }
                    ),
            }
    )
    public ResponseEntity<CidadeDTO> obterPorId(
            @PathVariable @Positive @NotNull Long id
    ) {
        var response = this.cidadeService.obterPorId(id);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/pesquisar/{pesquisa}")
    @Operation(
            summary = "Pesquisar cidade por um termo",
            description = "Pesquisar cidade por um termo",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "success",
                            content = {
                                    @Content(
                                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                                            array = @ArraySchema(schema = @Schema(implementation = CidadeDTO.class))
                                    )
                            }
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Bad request",
                            content = {
                                    @Content(schema = @Schema(implementation = ExceptionDTO.class))
                            }
                    ),
                    @ApiResponse(
                            responseCode = "401",
                            description = "Unauthorized",
                            content = {
                                    @Content(schema = @Schema(implementation = ExceptionDTO.class))
                            }
                    ),
                    @ApiResponse(
                            responseCode = "403",
                            description = "Forbidden",
                            content = {
                                    @Content(schema = @Schema(implementation = ExceptionDTO.class))
                            }
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Not found",
                            content = {
                                    @Content(schema = @Schema(implementation = ExceptionDTO.class))
                            }
                    ),
                    @ApiResponse(
                            responseCode = "500",
                            description = "Internal server error",
                            content = {
                                    @Content(schema = @Schema(implementation = ExceptionDTO.class))
                            }
                    ),
            }
    )
    public ResponseEntity<List<CidadeDTO>> pesquisar(
            @PathVariable @NotNull @NotBlank String pesquisa
    ) {
        var response = this.cidadeService.pesquisar(pesquisa);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping
    @Operation(
            summary = "Inserir uma cidade",
            description = "Inserir uma cidade",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "success",
                            content = {
                                    @Content(
                                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                                            schema = @Schema(implementation = CidadeDTO.class)
                                    )
                            }
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Bad request",
                            content = {
                                    @Content(schema = @Schema(implementation = ExceptionDTO.class))
                            }
                    ),
                    @ApiResponse(
                            responseCode = "401",
                            description = "Unauthorized",
                            content = {
                                    @Content(schema = @Schema(implementation = ExceptionDTO.class))
                            }
                    ),
                    @ApiResponse(
                            responseCode = "403",
                            description = "Forbidden",
                            content = {
                                    @Content(schema = @Schema(implementation = ExceptionDTO.class))
                            }
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Not found",
                            content = {
                                    @Content(schema = @Schema(implementation = ExceptionDTO.class))
                            }
                    ),
                    @ApiResponse(
                            responseCode = "500",
                            description = "Internal server error",
                            content = {
                                    @Content(schema = @Schema(implementation = ExceptionDTO.class))
                            }
                    ),
            }
    )
    public ResponseEntity<CidadeDTO> inserir(@RequestBody @Valid CidadeDTO body) {
        var response = this.cidadeService.inserirOuAtualizar(body);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping
    @Operation(
            summary = "Atualizar uma cidade",
            description = "Atualizar uma cidade",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "success",
                            content = {
                                    @Content(
                                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                                            schema = @Schema(implementation = CidadeDTO.class)
                                    )
                            }
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Bad request",
                            content = {
                                    @Content(schema = @Schema(implementation = ExceptionDTO.class))
                            }
                    ),
                    @ApiResponse(
                            responseCode = "401",
                            description = "Unauthorized",
                            content = {
                                    @Content(schema = @Schema(implementation = ExceptionDTO.class))
                            }
                    ),
                    @ApiResponse(
                            responseCode = "403",
                            description = "Forbidden",
                            content = {
                                    @Content(schema = @Schema(implementation = ExceptionDTO.class))
                            }
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Not found",
                            content = {
                                    @Content(schema = @Schema(implementation = ExceptionDTO.class))
                            }
                    ),
                    @ApiResponse(
                            responseCode = "500",
                            description = "Internal server error",
                            content = {
                                    @Content(schema = @Schema(implementation = ExceptionDTO.class))
                            }
                    ),
            }
    )
    public ResponseEntity<CidadeDTO> atualizar(@RequestBody @Valid CidadeDTO body) {
        var response = this.cidadeService.inserirOuAtualizar(body);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Remover uma cidade por ID",
            description = "Remover uma cidade por ID",
            responses = {
                    @ApiResponse(responseCode = "204", description = "No content", content = @Content),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Bad request",
                            content = {
                                    @Content(schema = @Schema(implementation = ExceptionDTO.class))
                            }
                    ),
                    @ApiResponse(
                            responseCode = "401",
                            description = "Unauthorized",
                            content = {
                                    @Content(schema = @Schema(implementation = ExceptionDTO.class))
                            }
                    ),
                    @ApiResponse(
                            responseCode = "403",
                            description = "Forbidden",
                            content = {
                                    @Content(schema = @Schema(implementation = ExceptionDTO.class))
                            }
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Not found",
                            content = {
                                    @Content(schema = @Schema(implementation = ExceptionDTO.class))
                            }
                    ),
                    @ApiResponse(
                            responseCode = "500",
                            description = "Internal server error",
                            content = {
                                    @Content(schema = @Schema(implementation = ExceptionDTO.class))
                            }
                    ),
            }
    )
    public ResponseEntity<Void> remover(@PathVariable @Positive @NotNull Long id) {
        this.cidadeService.remover(id);

        return ResponseEntity.noContent().build();
    }
}
