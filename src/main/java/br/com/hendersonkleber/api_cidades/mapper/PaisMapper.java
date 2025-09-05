package br.com.hendersonkleber.api_cidades.mapper;

import br.com.hendersonkleber.api_cidades.dto.PaisDTO;
import br.com.hendersonkleber.api_cidades.entity.Pais;
import org.springframework.stereotype.Component;

@Component
public class PaisMapper {
    public Pais toEntity(PaisDTO dto) {
        if (dto == null) return null;

        Pais entity = new Pais();

        if (dto.getId() != null && dto.getId() > 0) {
            entity.setId(dto.getId());
        }

        entity.setNome(dto.getNome());
        entity.setSigla(dto.getSigla());
        entity.setCodigo(dto.getCodigo());

        return entity;
    }

    public PaisDTO toDTO(Pais entity) {
        if (entity == null) return null;

        PaisDTO dto = new PaisDTO();

        if (entity.getId() != null && entity.getId() > 0) {
            dto.setId(entity.getId());
        }

        dto.setNome(entity.getNome());
        dto.setSigla(entity.getSigla());
        dto.setCodigo(entity.getCodigo());

        return dto;
    }
}
