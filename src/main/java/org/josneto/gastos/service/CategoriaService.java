package org.josneto.gastos.service;

import org.josneto.gastos.model.Categoria;
import org.josneto.gastos.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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
        return repository.findById(id).orElseThrow();
    }

    public Categoria atualizar(Long id, Categoria obj){
            Categoria categoria = repository.getReferenceById(id);
            atualizarDados(categoria, obj);
            return repository.save(categoria);
    }

    private void atualizarDados(Categoria categoria, Categoria obj) {
        categoria.setNome(obj.getNome());
    }

    public void remover(Long id){
        repository.deleteById(id);
    }
}
