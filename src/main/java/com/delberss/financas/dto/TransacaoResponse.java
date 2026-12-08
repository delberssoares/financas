package com.delberss.financas.dto;

import com.delberss.financas.model.TipoTransacao;
import com.delberss.financas.model.Transacao;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TransacaoResponse(
        Long id,
        String descricao,
        BigDecimal valor,
        TipoTransacao tipoTransacao,
        LocalDate data,
        Long categoriaId,
        String categoriaNome
) {
    public static TransacaoResponse de(Transacao transacao) {
        return new TransacaoResponse(
                transacao.getId(),
                transacao.getDescricao(),
                transacao.getValor(),
                transacao.getTipoTransacao(),
                transacao.getData(),
                transacao.getCategoria().getId(),
                transacao.getCategoria().getNome()
        );
    }
}