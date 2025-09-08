package br.com.hendersonkleber.api_cidades.controller;

import br.com.hendersonkleber.api_cidades.factory.PaisPaginacaoResponseFactory;
import br.com.hendersonkleber.api_cidades.service.PaisService;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatusCode;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.doReturn;

@ExtendWith(MockitoExtension.class)
class PaisControllerTest {

    @Mock
    PaisService paisService;

    @InjectMocks
    br.com.hendersonkleber.api_cidades.controller.PaisController paisController;

    @Captor
    ArgumentCaptor<Integer> paginaCaptor;

    @Captor
    ArgumentCaptor<Integer> limiteCaptor;

    @Nested
    class ObterPaginado {
        @Test
        void shouldReturnHttpOK() {
            // primeira etapa - ARRANGE - prepara todos os mocks para a execução
            int pagina = 0;
            int limite = 10;

            // segunda etapa - ACT - executar o metodo a ser testado
            var response = paisController.obterPaginado(pagina, limite);

            // terceira etapa - ASSERT - verificar se a execução deu certo
            assertEquals(HttpStatusCode.valueOf(200), response.getStatusCode());
        }

        @Test
        void shouldPassCorrectParametersToService() {
            // primeira etapa - ARRANGE - prepara todos os mocks para a execução
            int pagina = 0;
            int limite = 10;

            doReturn(PaisPaginacaoResponseFactory.buildWithOneItem()).when(paisService).obterPaginado(paginaCaptor.capture(), limiteCaptor.capture());

            // segunda etapa - ACT - executar o metodo a ser testado
            var response = paisController.obterPaginado(pagina, limite);

            // terceira etapa - ASSERT - verificar se a execução deu certo
            assertEquals(pagina, paginaCaptor.getValue());
            assertEquals(limite, limiteCaptor.getValue());
        }

        @Test
        void shouldReturnResponseBodyCorrectly() {
            // primeira etapa - ARRANGE - prepara todos os mocks para a execução
            int pagina = 0;
            int limite = 10;

            var paginacao = PaisPaginacaoResponseFactory.buildWithOneItem();

            doReturn(paginacao).when(paisService).obterPaginado(anyInt(), anyInt());

            // segunda etapa - ACT - executar o metodo a ser testado
            var response = paisController.obterPaginado(pagina, limite);

            // terceira etapa - ASSERT - verificar se a execução deu certo
            assertNotNull(response);
            assertNotNull(response.getBody());
            assertNotNull(response.getBody().itens());

            assertEquals(paginacao.total(), response.getBody().total());
            assertEquals(paginacao.itens(), response.getBody().itens());
        }
    }
}