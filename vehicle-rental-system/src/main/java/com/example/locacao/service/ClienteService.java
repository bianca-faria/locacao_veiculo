package com.example.locacao.service;

import com.example.locacao.domain.cliente.Cliente;
import com.example.locacao.dto.request.ClienteRequest;
import com.example.locacao.dto.response.ClienteResponse;
import com.example.locacao.exception.NotFoundException;
import com.example.locacao.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;

    @Transactional
    public ClienteResponse create(ClienteRequest request) throws Exception {
        String cpfCnpj = request.getCpfCnpj();

        if (clienteRepository.findByCpfCnpj(cpfCnpj).isPresent()) {
            throw new Exception("CPF/CNPJ já cadastrado: " + cpfCnpj);
        }

        Cliente cliente = new Cliente();
        cliente.setNome(request.getName());
        cliente.setCpfCnpj(cpfCnpj);
        cliente.setTipoPessoa(request.getTipoPessoa());
        cliente.setEndereco(request.getEndereco());

        return clienteResponse(clienteRepository.save(cliente));
    }

    @Transactional(readOnly = true)
    public Cliente getEntity(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Cliente não encontrado: id=" + id));
    }

    @Transactional(readOnly = true)
    public ClienteResponse get(Long id) {
        return clienteResponse(getEntity(id));
    }

    @Transactional(readOnly = true)
    public List<ClienteResponse> list() {
        return clienteRepository.findAll()
                .stream()
                .map(this::clienteResponse)
                .toList();
    }

    @Transactional
    public void delete(Long id) {
        if (!clienteRepository.existsById(id)) {
            throw new NotFoundException("Cliente não encontrado: id=" + id);
        }
        clienteRepository.deleteById(id);
    }

    private ClienteResponse clienteResponse(Cliente cliente) {
        return ClienteResponse.builder()
                .id(cliente.getId())
                .nome(cliente.getNome())
                .cpfCnpj(cliente.getCpfCnpj())
                .tipoPessoa(cliente.getTipoPessoa())
                .endereco(cliente.getEndereco())
                .build();
    }
}
