package br.com.hendersonkleber.api_cidades.service;

import br.com.hendersonkleber.api_cidades.dto.CidadeDTO;
import br.com.hendersonkleber.api_cidades.dto.PaginacaoDTO;
import br.com.hendersonkleber.api_cidades.entity.Cidade;
import br.com.hendersonkleber.api_cidades.mapper.CidadeMapper;
import br.com.hendersonkleber.api_cidades.repository.CidadeRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CidadeService {
    private final CidadeRepository cidadeRepository;
    private final CidadeMapper cidadeMapper;

    public CidadeService(CidadeRepository cidadeRepository, CidadeMapper cidadeMapper) {
        this.cidadeRepository = cidadeRepository;
        this.cidadeMapper = cidadeMapper;
    }

    public PaginacaoDTO<CidadeDTO> obterPaginado(
            @PositiveOrZero int pagina,
            @Positive @Max(100) int limite
    ) {
        Page<Cidade> paginacao = this.cidadeRepository.findAll(PageRequest.of(pagina, limite));

        return new PaginacaoDTO<>(paginacao.get().map(this.cidadeMapper::toDTO).toList(), paginacao.getTotalElements());
    }

    public List<CidadeDTO> pesquisar(@NotNull @NotBlank String pesquisa) {
        return this.cidadeRepository.findAllByName(pesquisa).stream().map(this.cidadeMapper::toDTO).toList();
    }

    public CidadeDTO obterPorId(@Positive @NotNull Long id) {
        return this.cidadeRepository.findById(id)
                .map(this.cidadeMapper::toDTO)
                .orElseThrow(() -> new EntityNotFoundException("Cidade não existe na base de dados"));
    }

    public CidadeDTO inserirOuAtualizar(@Valid CidadeDTO dto) {
        Optional<Cidade> cidadeEncontrado = this.cidadeRepository.findFirstByIbgeOrderByIdAsc(dto.getIbge());

        Cidade entity = cidadeEncontrado.orElseGet(() -> this.cidadeRepository.save(this.cidadeMapper.toEntity(dto)));

        return this.cidadeMapper.toDTO(entity);
    }

    public void remover(@Positive @NotNull Long id) {
        if (!this.cidadeRepository.existsById(id)) {
            throw new EntityNotFoundException("Cidade não existe na base de dados");
        }

        this.cidadeRepository.deleteById(id);
    }
}
