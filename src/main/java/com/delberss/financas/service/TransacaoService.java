package com.delberss.financas.service;

import com.delberss.financas.dto.TransacaoRequest;
import com.delberss.financas.model.Transacao;
import com.delberss.financas.repository.TransacaoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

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

    public Transacao criar(TransacaoRequest request) {
        Transacao transacao = new Transacao();
        preencher(transacao, request);
        return repository.save(transacao);
    }

    public List<Transacao> listar(YearMonth mes) {
        return repository.findByDataBetweenOrderByDataDesc(mes.atDay(1), mes.atEndOfMonth());
    }

    public Transacao buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Transação não encontrada"));
    }

    public Transacao atualizar(Long id, TransacaoRequest request) {
        Transacao transacao = buscar(id);
        preencher(transacao, request);
        return repository.save(transacao);
    }

    public void excluir(Long id) {
        Transacao transacao = buscar(id);
        repository.delete(transacao);
    }

    private void preencher(Transacao transacao, TransacaoRequest request) {
        transacao.setDescricao(request.descricao());
        transacao.setValor(request.valor());
        transacao.setTipoTransacao(request.tipoTransacao());
        transacao.setData(request.data());
        transacao.setCategoria(categoriaService.buscar(request.categoriaId()));
    }
}