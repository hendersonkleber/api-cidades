package br.com.hendersonkleber.api_cidades.dto;

import java.util.List;

public record PaginacaoDTO<T>(List<T> itens, long total) {}
