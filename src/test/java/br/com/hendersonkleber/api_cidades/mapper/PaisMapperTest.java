package br.com.hendersonkleber.api_cidades.mapper;

import br.com.hendersonkleber.api_cidades.factory.PaisDTOFactory;
import br.com.hendersonkleber.api_cidades.factory.PaisFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PaisMapperTest {

    private final PaisMapper paisMapper = new PaisMapper();

    @Test
    void toEntity() {
        // arrange
        var input = PaisDTOFactory.build();

        // act
        var output = paisMapper.toEntity(input);

        // assert
        assertEquals(input.getId(), output.getId());
        assertEquals(input.getNome(), output.getNome());
        assertEquals(input.getSigla(), output.getSigla());
        assertEquals(input.getCodigo(), output.getCodigo());
    }

    @Test
    void toDTO() {
        // arrange
        var input = PaisFactory.build();

        // act
        var output = paisMapper.toDTO(input);

        // assert
        assertEquals(input.getId(), output.getId());
        assertEquals(input.getNome(), output.getNome());
        assertEquals(input.getSigla(), output.getSigla());
        assertEquals(input.getCodigo(), output.getCodigo());
    }
}