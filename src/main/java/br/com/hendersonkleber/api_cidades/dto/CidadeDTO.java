package br.com.hendersonkleber.api_cidades.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class CidadeDTO {
    private Long id;

    @NotNull(message = "Nome é obrigatório")
    @NotBlank(message = "Nome é obrigatório")
    @Size(max = 60, message = "Nome deve ter no máximo 60 caracteres")
    private String nome;

    @Pattern(regexp = "^(?i)(AC|AP|AL|AM|BA|CE|DF|ES|GO|MA|MT|MS|MG|PA|PB|PE|PI|PR|RJ|RN|RS|RR|RO|SC|SE|SP|TO)$", message = "UF inválida")
    private String uf;

    @Pattern(regexp = "\\d{7}", message = "IBGE deve ter 7 digítos")
    private String ibge;

    @Pattern(regexp = "\\d{4}", message = "Código TOM deve ter 4 digítos")
    private String tom;

    @Valid
    private PaisDTO pais;

    public CidadeDTO() {
    }

    public CidadeDTO(Long id, String nome, String uf, String ibge, String tom, PaisDTO pais) {
        this.id = id;
        this.nome = nome;
        this.uf = uf;
        this.ibge = ibge;
        this.tom = tom;
        this.pais = pais;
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

    public String getUf() {
        return uf;
    }

    public void setUf(String uf) {
        this.uf = uf;
    }

    public String getIbge() {
        return ibge;
    }

    public void setIbge(String ibge) {
        this.ibge = ibge;
    }

    public String getTom() {
        return tom;
    }

    public void setTom(String tom) {
        this.tom = tom;
    }

    public PaisDTO getPais() {
        return pais;
    }

    public void setPais(PaisDTO pais) {
        this.pais = pais;
    }
}
