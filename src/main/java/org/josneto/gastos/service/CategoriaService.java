package org.josneto.gastos.service;

import org.josneto.gastos.dto.NovaCategoria;
import org.josneto.gastos.exception.RecursoNaoEncontradoException;
import org.josneto.gastos.model.Categoria;
import org.josneto.gastos.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository repository;


    public CategoriaService(CategoriaRepository repository) {
        this.repository = repository;
    }

    public List<Categoria> listar(){
        return repository.findAll();
    }

    public Categoria criar(String nome){
        return repository.save(new Categoria(null, nome));
    }

    public Categoria buscarPorId(Long id){
        return buscarEntidade(id);
    }

    public Categoria atualizar(Long id, NovaCategoria obj){
            Categoria categoria = buscarEntidade(id);
            categoria.setNome(obj.nome());
            return repository.save(categoria);
    }

    public void remover(Long id){
        buscarEntidade(id);
        repository.deleteById(id);
    }

    private Categoria buscarEntidade(Long id){
        return repository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada"));
    }
}
