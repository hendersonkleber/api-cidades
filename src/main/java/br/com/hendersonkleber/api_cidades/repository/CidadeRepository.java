package br.com.hendersonkleber.api_cidades.repository;

import br.com.hendersonkleber.api_cidades.entity.Cidade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CidadeRepository extends JpaRepository<Cidade, Long> {
    Optional<Cidade> findFirstByIbgeOrderByIdAsc(String ibge);

    @Query("SELECT c FROM Cidade c WHERE LOWER(c.nome) LIKE LOWER(CONCAT('%',:pesquisa, '%'))")
    List<Cidade> findAllByName(@Param("pesquisa") String pesquisa);
}
