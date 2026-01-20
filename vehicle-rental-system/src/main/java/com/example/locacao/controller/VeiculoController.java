package com.example.locacao.controller;

import com.example.locacao.dto.request.CaminhaoRequest;
import com.example.locacao.dto.request.CarroRequest;
import com.example.locacao.dto.request.MotoRequest;
import com.example.locacao.dto.response.VeiculoResponse;
import com.example.locacao.service.VeiculoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/veiculos")
@RequiredArgsConstructor
public class VeiculoController {

    private final VeiculoService veiculoService;

    @PostMapping("/carros")
    @ResponseStatus(HttpStatus.CREATED)
    public VeiculoResponse criarCarro(@Valid @RequestBody CarroRequest request) throws Exception {
        return veiculoService.criarCarro(request);
    }

    @PostMapping("/motos")
    @ResponseStatus(HttpStatus.CREATED)
    public VeiculoResponse criarMoto(@Valid @RequestBody MotoRequest request) throws Exception {
        return veiculoService.criarMoto(request);
    }

    @PostMapping("/caminhoes")
    @ResponseStatus(HttpStatus.CREATED)
    public VeiculoResponse criarCaminhao(@Valid @RequestBody CaminhaoRequest request) throws Exception {
        return veiculoService.criarCaminhao(request);
    }

    @GetMapping
    public List<VeiculoResponse> listar() {
        return veiculoService.listar();
    }

    @GetMapping("/{id}")
    public VeiculoResponse buscarPorId(@PathVariable Long id) {
        return veiculoService.buscar(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        veiculoService.excluir(id);
    }
}
