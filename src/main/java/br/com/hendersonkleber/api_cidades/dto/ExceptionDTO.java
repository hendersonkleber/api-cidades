package br.com.hendersonkleber.api_cidades.dto;

import java.time.LocalDateTime;
import java.util.List;

public record ExceptionDTO(
        LocalDateTime dataHora,
        String caminho,
        int codigo,
        String descricao,
        List<String> mensagens
) {}
