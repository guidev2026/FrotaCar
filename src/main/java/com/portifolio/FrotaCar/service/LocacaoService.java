package com.portifolio.FrotaCar.service;

import com.portifolio.FrotaCar.dto.request.LocacaoResquestDTO;
import com.portifolio.FrotaCar.dto.response.LocacaoResponseDTO;
import com.portifolio.FrotaCar.model.Cliente;
import com.portifolio.FrotaCar.model.Locacao;
import com.portifolio.FrotaCar.model.Veiculo;
import com.portifolio.FrotaCar.repository.ClienteRepository;
import com.portifolio.FrotaCar.repository.LocacaoRepository;
import com.portifolio.FrotaCar.repository.VeiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LocacaoService {
    @Autowired
    private LocacaoRepository locacaoRepository;
    @Autowired
    private ClienteRepository clienteRepository;
    @Autowired
    private VeiculoRepository veiculoRepository;

    public LocacaoResponseDTO salvar(LocacaoResquestDTO dto){
        Locacao locacaoEntity = new Locacao();
        Veiculo veiculoAchado = veiculoRepository.findById(dto.veiculoId())
                        .orElseThrow(() -> new RuntimeException("Veiculo não encontrado"));
        Cliente clienteAchado = clienteRepository.findById(dto.clienteId())
                        .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        locacaoEntity.setVeiculo(veiculoAchado);
        locacaoEntity.setCliente(clienteAchado);
        locacaoEntity.setDataDevolucao(dto.dataDevolucao());
        locacaoEntity.setDataRetirada(dto.dataRetirada());

        Locacao locacaoSalva = locacaoRepository.save(locacaoEntity);

        return new LocacaoResponseDTO(
            locacaoSalva.getId(),
            locacaoSalva.getCliente().getId(),
            locacaoSalva.getVeiculo().getId(),
            locacaoSalva.getDataRetirada(),
            locacaoSalva.getDataDevolucao()
        );
    }

    public List<LocacaoResponseDTO> listarTodos(){
        List<Locacao> locacoes = locacaoRepository.findAll();

        return locacoes.stream()
                .map( locacao -> new LocacaoResponseDTO(
                        locacao.getId(),
                        locacao.getCliente().getId(),
                        locacao.getVeiculo().getId(),
                        locacao.getDataRetirada(),
                        locacao.getDataDevolucao()
                )).toList();
    }

    public LocacaoResponseDTO buscarPorId(Long id){
        Locacao locacao = locacaoRepository.findById(id).orElseThrow(()-> new RuntimeException("Locação não localizada"));

            return new LocacaoResponseDTO(
                    locacao.getId(),
                    locacao.getCliente().getId(),
                    locacao.getVeiculo().getId(),
                    locacao.getDataRetirada(),
                    locacao.getDataDevolucao()
            );
    }

    public LocacaoResponseDTO atualizar(Long id, LocacaoResquestDTO dto){
        Locacao locacao = locacaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Locacao não encontrada"));

        Veiculo veiculoEncontrado = veiculoRepository.findById(dto.veiculoId())
                .orElseThrow(() -> new RuntimeException("Veiculo não encontrado"));

        Cliente clienteENcontrado = clienteRepository.findById(dto.clienteId()).orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        locacao.setCliente(clienteENcontrado);
        locacao.setVeiculo(veiculoEncontrado);
        locacao.setDataRetirada(dto.dataRetirada());
        locacao.setDataDevolucao(dto.dataDevolucao());

        Locacao locacaoAtulizada = locacaoRepository.save(locacao);

        return new LocacaoResponseDTO(
                locacaoAtulizada.getId(),
                locacaoAtulizada.getCliente().getId(),
                locacaoAtulizada.getVeiculo().getId(),
                locacaoAtulizada.getDataRetirada(),
                locacaoAtulizada.getDataDevolucao()
        );
    }

    public void deletar(Long id){
        Locacao locacao = locacaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Locaçião não encontrada"));

        locacaoRepository.delete(locacao);
    }
}
