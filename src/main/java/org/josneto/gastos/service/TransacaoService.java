package org.josneto.gastos.service;

import org.josneto.gastos.dto.SaldoResponse;
import org.josneto.gastos.dto.TotalPorCategoria;
import org.josneto.gastos.dto.TransacaoRequest;
import org.josneto.gastos.dto.TransacaoResponse;
import org.josneto.gastos.exception.RecursoNaoEncontradoException;
import org.josneto.gastos.model.Categoria;
import org.josneto.gastos.model.Transacao;
import org.josneto.gastos.model.enums.TipoTransacao;
import org.josneto.gastos.repository.TransacaoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

@Service
public class TransacaoService {

    private final TransacaoRepository repository;
    private final CategoriaService categoriaService;
    

    public TransacaoService(TransacaoRepository repository, CategoriaService categoriaService) {
        this.repository = repository;
        this.categoriaService = categoriaService;
    }

    public TransacaoResponse criar(TransacaoRequest req){
        Categoria categoria = categoriaService.buscarPorId(req.categoriaId());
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

    public Page<TransacaoResponse> listar(LocalDate inicio, LocalDate fim, TipoTransacao tipoTransacao, Pageable  pageable){
        Page<Transacao> transacoes;
        if (tipoTransacao != null && inicio != null && fim != null){
            transacoes = repository.findByTipoTransacaoAndDataBetween(tipoTransacao, inicio, fim, pageable);
        } else if (inicio != null && fim != null) {
            transacoes = repository.findByDataBetween(inicio, fim, pageable);
        } else if (tipoTransacao != null) {
            transacoes = repository.findByTipoTransacao(tipoTransacao, pageable);
        } else {
            transacoes = repository.findAllByOrderByDataDesc(pageable);
        }
        return transacoes.map(this::paraResponse);
    }

    public TransacaoResponse atualizar(Long id, TransacaoRequest req){
        Transacao transacao = buscarEntidade(id);
        Categoria categoria = categoriaService.buscarPorId(req.categoriaId());
        transacao.setDescricao(req.descricao());
        transacao.setValor(req.valor());
        transacao.setData(req.data());
        transacao.setTipoTransacao(req.tipoTransacao());
        transacao.setCategoria(categoria);

        return paraResponse(repository.save(transacao));
    }

    public SaldoResponse saldo(YearMonth mes){
        LocalDate inicio = mes.atDay(1);
        LocalDate fim = mes.atEndOfMonth();
        BigDecimal rec = repository.somar(TipoTransacao.RECEITA, inicio, fim);
        BigDecimal desp = repository.somar(TipoTransacao.DESPESA, inicio, fim);
        return new SaldoResponse(rec, desp, rec.subtract(desp));
    }

    public List<TotalPorCategoria> totalPorCategoria(YearMonth mes){
        LocalDate inicio = mes.atDay(1);
        LocalDate fim = mes.atEndOfMonth();
        return repository.totalPorCategoria(TipoTransacao.DESPESA, inicio, fim);
    }

    private Transacao buscarEntidade(Long id) {
        return repository
                .findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Transação não encontrada"));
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
