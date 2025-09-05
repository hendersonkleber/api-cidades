package br.com.hendersonkleber.api_cidades.repository;

import br.com.hendersonkleber.api_cidades.entity.Pais;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface PaisRepository extends JpaRepository<Pais, Long> {
    Optional<Pais> findFirstByCodigoOrderByIdAsc(String codigo);

    @Query("SELECT p FROM Pais p WHERE LOWER(p.nome) LIKE LOWER(CONCAT('%',:pesquisa, '%'))")
    List<Pais> findAllByName(@Param("pesquisa") String pesquisa);
}
