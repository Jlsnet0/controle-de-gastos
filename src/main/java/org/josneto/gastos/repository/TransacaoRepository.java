package org.josneto.gastos.repository;

import org.josneto.gastos.dto.TotalPorCategoria;
import org.josneto.gastos.model.Transacao;
import org.josneto.gastos.model.enums.TipoTransacao;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface TransacaoRepository extends JpaRepository<Transacao, Long> {
    boolean existsByCategoriaId(Long categoriaId);

    Page<Transacao> findByTipoTransacao(TipoTransacao tipoTransacao, Pageable pageable);

    Page<Transacao> findByDataBetween(LocalDate inicio, LocalDate fim, Pageable pageable);

    Page<Transacao> findAllByOrderByDataDesc(Pageable pageable);

    Page<Transacao> findByTipoTransacaoAndDataBetween(TipoTransacao tipoTransacao, LocalDate dataAfter, LocalDate dataBefore, Pageable pageable);

    @Query(
            "SELECT COALESCE(SUM (t.valor), 0) FROM Transacao t "
            + "WHERE t.tipoTransacao = :tipo "
            + "AND t.data BETWEEN :inicio AND :fim")
    BigDecimal somar(@Param("tipo") TipoTransacao tipoTransacao,
                     @Param("inicio") LocalDate inicio,
                     @Param("fim") LocalDate fim);

    @Query("""
    SELECT new org.josneto.gastos.dto.TotalPorCategoria(
        c.nome, SUM(t.valor))
    FROM Transacao t JOIN t.categoria c 
    WHERE t.tipoTransacao = :tipo 
    AND t.data BETWEEN :inicio AND :fim 
    GROUP BY c.nome 
    ORDER BY SUM(t.valor) DESC 
""")
    List<TotalPorCategoria>  totalPorCategoria(
            @Param("tipo") TipoTransacao tipoTransacao,
            @Param("inicio") LocalDate inicio,
            @Param("fim") LocalDate fim
    );
}
