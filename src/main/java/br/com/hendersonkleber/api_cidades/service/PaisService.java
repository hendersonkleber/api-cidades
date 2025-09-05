package br.com.hendersonkleber.api_cidades.service;

import br.com.hendersonkleber.api_cidades.dto.PaginacaoDTO;
import br.com.hendersonkleber.api_cidades.dto.PaisDTO;
import br.com.hendersonkleber.api_cidades.entity.Pais;
import br.com.hendersonkleber.api_cidades.mapper.PaisMapper;
import br.com.hendersonkleber.api_cidades.repository.PaisRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PaisService {
    private final PaisRepository paisRepository;
    private final PaisMapper paisMapper;

    public PaisService(PaisRepository paisRepository, PaisMapper paisMapper) {
        this.paisRepository = paisRepository;
        this.paisMapper = paisMapper;
    }

    public PaginacaoDTO<PaisDTO> obterPaginado(
            @PositiveOrZero int pagina,
            @Positive @Max(100) int limite
    ) {
        Page<Pais> paginacao = this.paisRepository.findAll(PageRequest.of(pagina, limite));

        return new PaginacaoDTO<>(paginacao.get().map(this.paisMapper::toDTO).toList(), paginacao.getTotalElements());
    }

    public List<PaisDTO> pesquisar(@NotNull @NotBlank String pesquisa) {
        return this.paisRepository.findAllByName(pesquisa).stream().map(this.paisMapper::toDTO).toList();
    }

    public PaisDTO obterPorId(@Positive @NotNull Long id) {
        return this.paisRepository.findById(id)
                .map(this.paisMapper::toDTO)
                .orElseThrow(() -> new EntityNotFoundException("País não existe na base de dados"));
    }

    public PaisDTO inserirOuAtualizar(@Valid PaisDTO dto) {
        Optional<Pais> paisEncontrado = this.paisRepository.findFirstByCodigoOrderByIdAsc(dto.getCodigo());

        Pais entity = paisEncontrado.orElseGet(() -> this.paisRepository.save(this.paisMapper.toEntity(dto)));

        return this.paisMapper.toDTO(entity);
    }

    public void remover(@Positive @NotNull Long id) {
        if (!this.paisRepository.existsById(id)) {
            throw new EntityNotFoundException("País não existe na base de dados");
        }

        this.paisRepository.deleteById(id);
    }
}
