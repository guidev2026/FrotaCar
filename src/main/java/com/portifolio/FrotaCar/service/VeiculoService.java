package com.portifolio.FrotaCar.service;

import com.portifolio.FrotaCar.dto.request.VeiculoRequestDTO;
import com.portifolio.FrotaCar.dto.response.VeiculoResponseDTO;
import com.portifolio.FrotaCar.model.Locacao;
import com.portifolio.FrotaCar.model.Veiculo;
import com.portifolio.FrotaCar.repository.VeiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VeiculoService {
    @Autowired
    private VeiculoRepository veiculoRepository;

    public VeiculoResponseDTO salvar(VeiculoRequestDTO dto){
        Veiculo veiculoEntity = new Veiculo();
        veiculoEntity.setAno(dto.ano());
        veiculoEntity.setMarca(dto.marca());
        veiculoEntity.setPlaca(dto.placa());
        veiculoEntity.setModelo(dto.modelo());

        Veiculo veiculoSalvo = veiculoRepository.save(veiculoEntity);
        return new VeiculoResponseDTO(
                veiculoSalvo.getId(),
                veiculoSalvo.getModelo(),
                veiculoSalvo.getMarca(),
                veiculoSalvo.getPlaca(),
                veiculoSalvo.getAno()
        );
    }

    public List<VeiculoResponseDTO> listarTodos(){
        List<Veiculo> veiculos = veiculoRepository.findAll();

        return veiculos.stream()
                .map(veiculo -> new VeiculoResponseDTO(
                        veiculo.getId(),
                        veiculo.getPlaca(),
                        veiculo.getMarca(),
                        veiculo.getModelo(),
                        veiculo.getAno()
                )).toList();
    }

    public VeiculoResponseDTO buscarPorId(Long id){
        Veiculo veiculo = veiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Veiculo não encontrado"));

        return new VeiculoResponseDTO(
                veiculo.getId(),
                veiculo.getModelo(),
                veiculo.getMarca(),
                veiculo.getPlaca(),
                veiculo.getAno()
        );
    }

    public VeiculoResponseDTO atualizar(Long id, VeiculoRequestDTO dto){
        Veiculo veiculo = veiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Veiculo não encontrado"));

        veiculo.setModelo(dto.modelo());
        veiculo.setMarca(dto.marca());
        veiculo.setPlaca(dto.placa());
        veiculo.setAno(dto.ano());

        Veiculo veiculoSalvo = veiculoRepository.save(veiculo);

        return new VeiculoResponseDTO(
                veiculoSalvo.getId(),
                veiculoSalvo.getPlaca(),
                veiculoSalvo.getMarca(),
                veiculoSalvo.getModelo(),
                veiculoSalvo.getAno()
        );
    }

    public void deletar(Long id){
        Veiculo veiculo = veiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Veiculo não encontrado"));

        veiculoRepository.delete(veiculo);
    }
}
