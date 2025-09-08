package br.com.hendersonkleber.api_cidades.controller;

import br.com.hendersonkleber.api_cidades.dto.ExceptionDTO;
import br.com.hendersonkleber.api_cidades.dto.PaginacaoDTO;
import br.com.hendersonkleber.api_cidades.dto.PaisDTO;
import br.com.hendersonkleber.api_cidades.service.PaisService;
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
@RequestMapping("/paises")
@Tag(name = "Paises", description = "Endpoints para gerenciar paises")
public class PaisController {

    private final PaisService paisService;

    public PaisController(PaisService paisService) {
        this.paisService = paisService;
    }

    @GetMapping
    @Operation(
            summary = "Obter paises paginado",
            description = "Obter paises paginado",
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
    public ResponseEntity<PaginacaoDTO<PaisDTO>> obterPaginado(
            @RequestParam(defaultValue = "0") @PositiveOrZero int pagina,
            @RequestParam(defaultValue = "10") @Positive @Max(100) int limite
    ) {
        var response = this.paisService.obterPaginado(pagina, limite);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Obter pais por ID",
            description = "Obter pais por ID",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "success",
                            content = {
                                    @Content(
                                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                                            schema = @Schema(implementation = PaisDTO.class)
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
    public ResponseEntity<PaisDTO> obterPorId(
            @PathVariable @Positive @NotNull Long id
    ) {
        var response = this.paisService.obterPorId(id);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/pesquisar/{pesquisa}")
    @Operation(
            summary = "Pesquisa paises por um termo",
            description = "Pesquisa paises por um termo",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "success",
                            content = {
                                    @Content(
                                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                                            array = @ArraySchema(schema = @Schema(implementation = PaisDTO.class))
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
    public ResponseEntity<List<PaisDTO>> pesquisar(
            @PathVariable @NotNull @NotBlank String pesquisa
    ) {
        var response = this.paisService.pesquisar(pesquisa);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping
    @Operation(
            summary = "Inserir um país",
            description = "Inserir um país",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "success",
                            content = {
                                    @Content(
                                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                                            schema = @Schema(implementation = PaisDTO.class)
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
    public ResponseEntity<PaisDTO> inserir(@RequestBody @Valid PaisDTO body) {
        var response = this.paisService.inserirOuAtualizar(body);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping
    @Operation(
            summary = "Atualizar um país",
            description = "Atualizar um país",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "success",
                            content = {
                                    @Content(
                                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                                            schema = @Schema(implementation = PaisDTO.class)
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
    public ResponseEntity<PaisDTO> atualizar(@RequestBody @Valid PaisDTO body) {
        var response = this.paisService.inserirOuAtualizar(body);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Remover um país por ID",
            description = "Remover um país por ID",
            responses = {
                    @ApiResponse(responseCode = "204", description = "no content", content = @Content),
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
        this.paisService.remover(id);

        return ResponseEntity.noContent().build();
    }

}
