package com.example.locacao.controller;

import com.example.locacao.dto.request.SolicitacaoAluguelRequest;
import com.example.locacao.dto.response.AluguelResponse;
import com.example.locacao.service.AluguelService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/locacoes")
@RequiredArgsConstructor
public class LocacaoController {

    private final AluguelService aluguelService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AluguelResponse create(@Valid @RequestBody SolicitacaoAluguelRequest request) throws Exception {
        return aluguelService.create(request);
    }

    @GetMapping
    public List<AluguelResponse> list() {
        return aluguelService.list();
    }

    @GetMapping("/{id}")
    public AluguelResponse get(@PathVariable Long id) {
        return aluguelService.get(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        aluguelService.delete(id);
    }
}
