package com.portifolio.FrotaCar.service;

import com.portifolio.FrotaCar.dto.request.ClienteRequestDTO;
import com.portifolio.FrotaCar.dto.response.ClienteResponseDTO;
import com.portifolio.FrotaCar.model.Cliente;
import com.portifolio.FrotaCar.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public ClienteResponseDTO salvar(ClienteRequestDTO dto){
        Cliente clienteEntity = new Cliente();
        clienteEntity.setNome(dto.nome());
        clienteEntity.setEmail(dto.email());
        clienteEntity.setCnh(dto.cnh());
        clienteEntity.setCpf(dto.cpf());

        Cliente clienteSalvo = clienteRepository.save(clienteEntity);
        return new ClienteResponseDTO(
                clienteSalvo.getId(),
                clienteSalvo.getNome(),
                clienteSalvo.getEmail(),
                clienteSalvo.getCpf(),
                clienteSalvo.getCnh()
        );
    }

    public List<ClienteResponseDTO> listarTodos(){
        List<Cliente> clientes = clienteRepository.findAll();

        return clientes.stream()
                .map(cliente -> new ClienteResponseDTO(
                        cliente.getId(),
                        cliente.getNome(),
                        cliente.getEmail(),
                        cliente.getCpf(),
                        cliente.getCnh()
                )).toList();
     }

    public ClienteResponseDTO buscarPorId(Long id){
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        return new ClienteResponseDTO(
                cliente.getId(),
                cliente.getNome(),
                cliente.getEmail(),
                cliente.getCpf(),
                cliente.getCnh()
        );
    }

    public ClienteResponseDTO atualizar(Long id, ClienteRequestDTO dto){
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        cliente.setNome(dto.nome());
        cliente.setEmail(dto.email());
        cliente.setCpf(dto.cpf());
        cliente.setCnh(dto.cnh());

        Cliente clienteAtualizado = clienteRepository.save(cliente);

        return new ClienteResponseDTO(
                clienteAtualizado.getId(),
                clienteAtualizado.getNome(),
                clienteAtualizado.getEmail(),
                clienteAtualizado.getCpf(),
                clienteAtualizado.getCnh()
        );
    }

    public void deletar(Long id){
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        clienteRepository.delete(cliente);
    }
}
