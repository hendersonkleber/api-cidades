package br.com.hendersonkleber.api_cidades.factory;

import br.com.hendersonkleber.api_cidades.dto.PaginacaoDTO;
import br.com.hendersonkleber.api_cidades.dto.PaisDTO;

import java.util.List;

public class PaisPaginacaoResponseFactory {

    public static PaginacaoDTO<PaisDTO> buildWithOneItem() {
        var pais = PaisDTOFactory.build();

        return new PaginacaoDTO<>(List.of(pais), 1);
    }
}
