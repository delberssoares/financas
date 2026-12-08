package com.delberss.financas.controller;

import com.delberss.financas.dto.TransacaoRequest;
import com.delberss.financas.dto.TransacaoResponse;
import com.delberss.financas.service.TransacaoService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.YearMonth;
import java.util.List;

@RestController
@RequestMapping("/api/transacoes")
public class TransacaoController {

    private final TransacaoService service;

    public TransacaoController(TransacaoService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TransacaoResponse criar(@Valid @RequestBody TransacaoRequest request) {
        return TransacaoResponse.de(service.criar(request));
    }

    @GetMapping
    public List<TransacaoResponse> listar(
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM") YearMonth mes) {
        YearMonth mesConsultado = mes != null ? mes : YearMonth.now();
        return service.listar(mesConsultado).stream()
                .map(TransacaoResponse::de)
                .toList();
    }

    @GetMapping("/{id}")
    public TransacaoResponse buscar(@PathVariable Long id) {
        return TransacaoResponse.de(service.buscar(id));
    }

    @PutMapping("/{id}")
    public TransacaoResponse atualizar(@PathVariable Long id,
                                       @Valid @RequestBody TransacaoRequest request) {
        return TransacaoResponse.de(service.atualizar(id, request));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}