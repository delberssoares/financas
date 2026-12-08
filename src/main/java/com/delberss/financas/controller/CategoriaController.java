package com.delberss.financas.controller;

import com.delberss.financas.dto.CategoriaRequest;
import com.delberss.financas.dto.CategoriaResponse;
import com.delberss.financas.model.Categoria;
import com.delberss.financas.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    private final CategoriaService service;

    public CategoriaController(CategoriaService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoriaResponse criar(@Valid @RequestBody CategoriaRequest request) {
        Categoria categoria = service.criar(request);
        return CategoriaResponse.de(categoria);
    }

    @GetMapping
    public List<CategoriaResponse> listar() {
        return service.listar().stream()
                .map(CategoriaResponse::de)
                .toList();
    }
}