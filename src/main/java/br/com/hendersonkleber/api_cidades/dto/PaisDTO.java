package br.com.hendersonkleber.api_cidades.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class PaisDTO {
    private Long id;

    @NotNull(message = "Nome é um campo obrigatório")
    @NotBlank(message = "Nome é um campo obrigatório")
    @Size(max = 60, message = "Nome deve ter no máximo 60 caracteres")
    private String nome;

    @NotNull(message = "Sigla é um campo obrigatório")
    @NotBlank(message = "Sigla é um campo obrigatório")
    @Size(max = 3, message = "Sigla deve ter no máximo 3 caracteres")
    private String sigla;

    @Pattern(regexp = "^\\d{1,4}$", message = "Código deve conter entre 1 e 4 dígitos")
    private String codigo;

    public PaisDTO() {
    }

    public PaisDTO(Long id, String nome, String sigla, String codigo) {
        this.id = id;
        this.nome = nome;
        this.sigla = sigla;
        this.codigo = codigo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSigla() {
        return sigla;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
}
