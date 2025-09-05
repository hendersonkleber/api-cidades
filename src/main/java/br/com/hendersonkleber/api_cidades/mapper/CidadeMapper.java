package br.com.hendersonkleber.api_cidades.mapper;

import br.com.hendersonkleber.api_cidades.dto.CidadeDTO;
import br.com.hendersonkleber.api_cidades.dto.PaisDTO;
import br.com.hendersonkleber.api_cidades.entity.Cidade;
import br.com.hendersonkleber.api_cidades.entity.Pais;
import org.springframework.stereotype.Component;

@Component
public class CidadeMapper {
    private final PaisMapper paisMapper;

    public CidadeMapper(PaisMapper paisMapper) {
        this.paisMapper = paisMapper;
    }

    public Cidade toEntity(CidadeDTO dto) {
        if (dto == null) return null;

        Cidade entity = new Cidade();

        if (dto.getId() != null && dto.getId() > 0) {
            entity.setId(dto.getId());
        }

        entity.setNome(dto.getNome());
        entity.setUf(dto.getUf());
        entity.setIbge(dto.getIbge());
        entity.setTom(dto.getTom());

        if (dto.getPais() != null) {
            Pais pais = this.paisMapper.toEntity(dto.getPais());
            entity.setPais(pais);
        }

        return entity;
    }

    public CidadeDTO toDTO(Cidade entity) {
        if (entity == null) return null;

        CidadeDTO dto = new CidadeDTO();

        if (entity.getId() != null && entity.getId() > 0) {
            dto.setId(entity.getId());
        }

        dto.setNome(entity.getNome());
        dto.setUf(entity.getUf());
        dto.setIbge(entity.getIbge());
        dto.setTom(entity.getTom());

        if (entity.getPais() != null) {
            PaisDTO pais = this.paisMapper.toDTO(entity.getPais());
            dto.setPais(pais);
        }

        return dto;
    }
}
