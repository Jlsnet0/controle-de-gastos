package org.josneto.gastos.repository;

import org.josneto.gastos.model.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransacaoRepository extends JpaRepository<Transacao, Long> {
    boolean existsByCategoriaId(Long categoriaId);
}
