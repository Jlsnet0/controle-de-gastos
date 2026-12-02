package org.josneto.gastos.repository;

import org.josneto.gastos.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    boolean existsByNome(String categoriaId);
}
