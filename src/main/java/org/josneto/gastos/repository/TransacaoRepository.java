package org.josneto.gastos.repository;

import org.josneto.gastos.model.Transacao;
import org.josneto.gastos.model.enums.TipoTransacao;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface TransacaoRepository extends JpaRepository<Transacao, Long> {
    boolean existsByCategoriaId(Long categoriaId);

    Page<Transacao> findByTipoTransacao(TipoTransacao tipoTransacao, Pageable pageable);

    Page<Transacao> findByDataBetween(LocalDate inicio, LocalDate fim, Pageable pageable);

    Page<Transacao> findAllByOrderByDataDesc(Pageable pageable);

    Page<Transacao> findByTipoTransacaoAndDataBetween(TipoTransacao tipoTransacao, LocalDate dataAfter, LocalDate dataBefore, Pageable pageable);
}
