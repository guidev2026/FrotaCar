package com.portifolio.FrotaCar.controller;

import com.portifolio.FrotaCar.dto.request.ClienteRequestDTO;
import com.portifolio.FrotaCar.dto.response.ClienteResponseDTO;
import com.portifolio.FrotaCar.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {
    @Autowired
    ClienteService clienteService;

    @PostMapping
    public ClienteResponseDTO salvar(@RequestBody @Valid ClienteRequestDTO dto){
        return clienteService.salvar(dto);
    }

    @GetMapping
    public List<ClienteResponseDTO> listarTodos(){
        return clienteService.listarTodos();
    }

    @GetMapping("/{id}")
    public ClienteResponseDTO buscarPorId(@PathVariable Long id){
        return clienteService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public ClienteResponseDTO atualizar(@PathVariable Long id, @RequestBody ClienteRequestDTO dto){
        return clienteService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        clienteService.deletar(id);
    }
}
