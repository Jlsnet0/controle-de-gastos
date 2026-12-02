package org.josneto.gastos.service;

import org.josneto.gastos.dto.NovaCategoria;
import org.josneto.gastos.exception.RecursoNaoEncontradoException;
import org.josneto.gastos.exception.RegraNegocioException;
import org.josneto.gastos.model.Categoria;
import org.josneto.gastos.repository.CategoriaRepository;
import org.josneto.gastos.repository.TransacaoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository repository;
    private final TransacaoRepository transacaoRepository;


    public CategoriaService(CategoriaRepository repository, TransacaoRepository transacaoRepository) {
        this.repository = repository;
        this.transacaoRepository = transacaoRepository;
    }

    public List<Categoria> listar(){
        return repository.findAll();
    }

    public Categoria criar(String nome){
        if (repository.existsByNome(nome)){
            throw new RegraNegocioException("Nome em uso");
        }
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
        if(transacaoRepository.existsByCategoriaId(id)){
            throw new RegraNegocioException("Categoria em uso");
        }
        repository.deleteById(id);
    }

    private Categoria buscarEntidade(Long id){
        return repository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada"));
    }
}
