package com.example.locacao.service;

import com.example.locacao.domain.veiculo.*;
import com.example.locacao.dto.request.CaminhaoRequest;
import com.example.locacao.dto.request.CarroRequest;
import com.example.locacao.dto.request.MotoRequest;
import com.example.locacao.dto.response.VeiculoResponse;
import com.example.locacao.exception.NotFoundException;
import com.example.locacao.repository.VeiculoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VeiculoService {

    private final VeiculoRepository veiculoRepository;

    @Transactional
    public VeiculoResponse criarCarro(CarroRequest request) throws Exception {
        garantirPlacaUnica(request.getPlaca());

        Carro carro = new Carro();
        carro.setModelo(request.getModelo());
        carro.setMarca(request.getMarca());
        carro.setPlaca(request.getPlaca().toUpperCase());
        carro.setValorDiaria(request.getValorDiaria());
        carro.setArCondicionado(request.getArCondicionado());

        return paraResponse(veiculoRepository.save(carro));
    }

    @Transactional
    public VeiculoResponse criarMoto(MotoRequest request) throws Exception {
        garantirPlacaUnica(request.getPlaca());

        Moto moto = new Moto();
        moto.setModelo(request.getModelo());
        moto.setMarca(request.getMarca());
        moto.setPlaca(request.getPlaca().toUpperCase());
        moto.setValorDiaria(request.getValorDiaria());
        moto.setCilindradas(request.getCilindrada());
        moto.setPossuiBau(request.getPossuiBau());

        return paraResponse(veiculoRepository.save(moto));
    }

    @Transactional
    public VeiculoResponse criarCaminhao(CaminhaoRequest request) throws Exception {
        garantirPlacaUnica(request.getPlaca());

        Caminhao caminhao = new Caminhao();
        caminhao.setModelo(request.getModelo());
        caminhao.setMarca(request.getMarca());
        caminhao.setPlaca(request.getPlaca().toUpperCase());
        caminhao.setValorDiaria(request.getValorDiaria());
        caminhao.setCapacidadeCarga(request.getCapacidadeCarga());
        caminhao.setEixos(request.getEixos());

        return paraResponse(veiculoRepository.save(caminhao));
    }

    @Transactional(readOnly = true)
    public List<VeiculoResponse> listar() {
        return veiculoRepository.findAll()
                .stream()
                .map(this::paraResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public Veiculo buscarEntidade(Long id) {
        return veiculoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Veículo não encontrado: id=" + id));
    }

    @Transactional(readOnly = true)
    public VeiculoResponse buscar(Long id) {
        return paraResponse(buscarEntidade(id));
    }

    @Transactional
    public void excluir(Long id) {
        if (!veiculoRepository.existsById(id)) {
            throw new NotFoundException("Veículo não encontrado: id=" + id);
        }
        veiculoRepository.deleteById(id);
    }

    private void garantirPlacaUnica(String placa) throws Exception {
        String placaNormalizada = placa == null ? null : placa.toUpperCase();

        if (placaNormalizada != null &&
                veiculoRepository.findByPlaca(placaNormalizada).isPresent()) {
            throw new Exception("Placa já cadastrada: " + placaNormalizada);
        }
    }

    private VeiculoResponse paraResponse(Veiculo veiculo) {
        VeiculoResponse.VeiculoResponseBuilder builder = VeiculoResponse.builder()
                .id(veiculo.getId())
                .modelo(veiculo.getModelo())
                .marca(veiculo.getMarca())
                .placa(veiculo.getPlaca())
                .valorDiaria(veiculo.getValorDiaria());

        if (veiculo instanceof Carro c) {
            builder.tipo("CARRO")
                    .capacidadePassageiros(c.getCapacidadePassageiros())
                    .arCondicionado(c.getArCondicionado());

        } else if (veiculo instanceof Moto moto) {
            builder.tipo("MOTO")
                    .cilindradas(moto.getCilindradas())
                    .possuiBau(moto.getPossuiBau());

        } else if (veiculo instanceof Caminhao caminhao) {
            builder.tipo("CAMINHAO")
                    .capacidadeCarga(caminhao.getCapacidadeCarga())
                    .eixos(caminhao.getEixos());
        }

        return builder.build();
    }
}
