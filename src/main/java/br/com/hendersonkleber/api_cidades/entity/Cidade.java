package br.com.hendersonkleber.api_cidades.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "cidade")
public class Cidade {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @CreationTimestamp
    @Column(name = "criado_em", updatable = false)
    private LocalDateTime criadoEm;

    @UpdateTimestamp
    @Column(name = "atualizado_em")
    private LocalDateTime atualizadoEm;

    @Column(name = "nome", length = 60, nullable = false)
    private String nome;

    @Column(name = "uf", length = 2)
    private String uf;

    @Column(name = "ibge", length = 7)
    private String ibge;

    @Column(name = "tom", length = 4)
    private String tom;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "pais_id")
    private br.com.hendersonkleber.api_cidades.entity.Pais pais;

    public Cidade() {
    }

    public Cidade(Long id, LocalDateTime criadoEm, LocalDateTime atualizadoEm, String nome, String uf, String ibge, String tom, br.com.hendersonkleber.api_cidades.entity.Pais pais) {
        this.id = id;
        this.criadoEm = criadoEm;
        this.atualizadoEm = atualizadoEm;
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

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    public void setCriadoEm(LocalDateTime criadoEm) {
        this.criadoEm = criadoEm;
    }

    public LocalDateTime getAtualizadoEm() {
        return atualizadoEm;
    }

    public void setAtualizadoEm(LocalDateTime atualizadoEm) {
        this.atualizadoEm = atualizadoEm;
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

    public br.com.hendersonkleber.api_cidades.entity.Pais getPais() {
        return pais;
    }

    public void setPais(br.com.hendersonkleber.api_cidades.entity.Pais pais) {
        this.pais = pais;
    }
}
