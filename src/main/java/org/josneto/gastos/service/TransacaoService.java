package org.josneto.gastos.service;

import org.josneto.gastos.dto.TransacaoRequest;
import org.josneto.gastos.dto.TransacaoResponse;
import org.josneto.gastos.model.Categoria;
import org.josneto.gastos.model.Transacao;
import org.josneto.gastos.repository.CategoriaRepository;
import org.josneto.gastos.repository.TransacaoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransacaoService {

    private final TransacaoRepository repository;
    private final CategoriaRepository categoriaRepository;

    public TransacaoService(TransacaoRepository repository, CategoriaRepository categoriaRepository) {
        this.repository = repository;
        this.categoriaRepository = categoriaRepository;
    }

    public TransacaoResponse criar(TransacaoRequest req){
        Categoria categoria = buscarCategoria(req.categoriaId());
        Transacao transacao = new Transacao();
        transacao.setDescricao(req.descricao());
        transacao.setValor(req.valor());
        transacao.setData(req.data());
        transacao.setTipoTransacao(req.tipoTransacao());
        transacao.setCategoria(categoria);
        return paraResponse(repository.save(transacao));
    }

    public TransacaoResponse buscarPorId(Long id){
        return paraResponse(buscarEntidade(id));
    }

    public void remover(Long id){
        buscarEntidade(id);
        repository.deleteById(id);
    }

    public List<TransacaoResponse> listar(){
        return repository
                .findAll()
                .stream()
                .map(transacao -> paraResponse(transacao))
                .toList();
    }

    public TransacaoResponse atualizar(Long id, TransacaoRequest req){
        Transacao transacao = buscarEntidade(id);
        Categoria categoria = buscarCategoria(req.categoriaId());
        transacao.setDescricao(req.descricao());
        transacao.setValor(req.valor());
        transacao.setData(req.data());
        transacao.setTipoTransacao(req.tipoTransacao());
        transacao.setCategoria(categoria);

        return paraResponse(repository.save(transacao));
    }

    private Categoria buscarCategoria(Long id){
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada."));
    }

    private Transacao buscarEntidade(Long id) {
        return repository
                .findById(id)
                .orElseThrow(() -> new RuntimeException("Transação não encontrada"));
    }

    private TransacaoResponse paraResponse(Transacao t) {
        return new TransacaoResponse(
                t.getId(),
                t.getDescricao(),
                t.getValor(),
                t.getData(),
                t.getTipoTransacao(),
                t.getCategoria().getNome()
        );
    }
}
