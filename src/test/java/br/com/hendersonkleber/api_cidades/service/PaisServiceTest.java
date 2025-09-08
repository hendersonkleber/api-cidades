package br.com.hendersonkleber.api_cidades.service;

import br.com.hendersonkleber.api_cidades.dto.PaisDTO;
import br.com.hendersonkleber.api_cidades.entity.Pais;
import br.com.hendersonkleber.api_cidades.factory.PaisDTOFactory;
import br.com.hendersonkleber.api_cidades.mapper.PaisMapper;
import br.com.hendersonkleber.api_cidades.repository.PaisRepository;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PaisServiceTest {
    @Mock
    PaisRepository paisRepository;

    @Mock
    PaisMapper paisMapper;

    @InjectMocks
    PaisService paisService;

    @Captor
    ArgumentCaptor<Pais> paisCaptor;

    @Nested
    class InserirOuAtualizar {
        @Test
        void shouldSave() {
            // arrange
            PaisDTO input = PaisDTOFactory.build();

            Pais pais = new Pais();
            pais.setNome(input.getNome());
            pais.setSigla(input.getSigla());
            pais.setCodigo(input.getCodigo());

            when(paisMapper.toEntity(any(PaisDTO.class))).thenReturn(pais);

            // act
            paisService.inserirOuAtualizar(input);

            // assert
            verify(paisRepository, times(1)).findFirstByCodigoOrderByIdAsc(any());
            verify(paisRepository, times(1)).save(paisCaptor.capture());

            var entity = paisCaptor.getValue();

            assertEquals(input.getNome(), entity.getNome());
            assertEquals(input.getSigla(), entity.getSigla());
            assertEquals(input.getCodigo(), entity.getCodigo());
        }
    }
}