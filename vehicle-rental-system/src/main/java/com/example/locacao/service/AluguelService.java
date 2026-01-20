package com.example.locacao.service;

import com.example.locacao.domain.aluguel.Aluguel;
import com.example.locacao.domain.cliente.Cliente;
import com.example.locacao.domain.veiculo.Veiculo;
import com.example.locacao.dto.request.SolicitacaoAluguelRequest;
import com.example.locacao.dto.response.AluguelResponse;
import com.example.locacao.exception.NotFoundException;
import com.example.locacao.repository.AluguelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AluguelService {

    private final AluguelRepository aluguelRepository;
    private final VeiculoService veiculoService;
    private final ClienteService clienteService;

    @Transactional
    public AluguelResponse create(SolicitacaoAluguelRequest request) throws Exception {
        Veiculo veiculo = veiculoService.buscarEntidade(request.getVeiculoId());
        Cliente cliente = clienteService.getEntity(request.getClienteId());

        if (request.getDataInicio() == null || request.getDataFim() == null) {
            throw new Exception("Datas de início e fim são obrigatórias");
        }

        int dias = (int) ChronoUnit.DAYS.between(
                request.getDataInicio(),
                request.getDataFim()
        );

        if (dias <= 0) {
            throw new Exception("Data fim deve ser maior que data início");
        }

        boolean overlap =
                aluguelRepository.existePorVeiculoIdEDataInicioMenorQueEDataFimMaiorQue(
                        veiculo.getId(),
                        request.getDataInicio(),
                        request.getDataFim()
                );

        if (overlap) {
            throw new Exception("Veículo já está alugado no período informado");
        }

        Aluguel aluguel = new Aluguel();
        aluguel.setVeiculo(veiculo);
        aluguel.setCliente(cliente);
        aluguel.setDataInicio(request.getDataInicio());
        aluguel.setDataFim(request.getDataFim());
        aluguel.setTotalDiaria(veiculo.calcularTotalDiaria(dias));

        Aluguel aluguelSalvo = aluguelRepository.save(aluguel);
        return toResponse(aluguelSalvo, dias);
    }

    @Transactional(readOnly = true)
    public AluguelResponse get(Long id) {
        Aluguel aluguel = aluguelRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Locação não encontrada: id=" + id));

        int dias = (int) ChronoUnit.DAYS.between(
                aluguel.getDataInicio(),
                aluguel.getDataFim()
        );

        return toResponse(aluguel, dias);
    }

    @Transactional(readOnly = true)
    public List<AluguelResponse> list() {
        return aluguelRepository.findAll().stream()
                .map(a -> {
                    int dias = (int) ChronoUnit.DAYS.between(
                            a.getDataInicio(),
                            a.getDataFim()
                    );
                    return toResponse(a, dias);
                })
                .toList();
    }

    @Transactional
    public void delete(Long id) {
        if (!aluguelRepository.existsById(id)) {
            throw new NotFoundException("Locação não encontrada: id=" + id);
        }
        aluguelRepository.deleteById(id);
    }

    private AluguelResponse toResponse(Aluguel aluguel, int dias) {
        return AluguelResponse.builder()
                .id(aluguel.getId())
                .veiculoId(aluguel.getVeiculo().getId())
                .clienteId(aluguel.getCliente().getId())
                .dataInicio(aluguel.getDataInicio())
                .dataFim(aluguel.getDataFim())
                .dias(dias)
                .totalAluguel(aluguel.getTotalDiaria())
                .build();
    }
}
