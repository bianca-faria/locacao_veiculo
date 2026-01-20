package com.example.locacao.controller;

import com.example.locacao.dto.request.ClienteRequest;
import com.example.locacao.dto.response.ClienteResponse;
import com.example.locacao.service.ClienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cliente")
@RequiredArgsConstructor
public class ClienteController {

  private final ClienteService clientService;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public ClienteResponse create(@Valid @RequestBody ClienteRequest request) throws Exception{
    return clientService.create(request);
  }

  @GetMapping
  public List<ClienteResponse> list() {
    return clientService.list();
  }

  @GetMapping("/{id}")
  public ClienteResponse get(@PathVariable Long id) {
    return clientService.get(id);
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable Long id) {
    clientService.delete(id);
  }
}
