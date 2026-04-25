package com.portifolio.FrotaCar.controller;

import com.portifolio.FrotaCar.dto.request.VeiculoRequestDTO;
import com.portifolio.FrotaCar.dto.response.VeiculoResponseDTO;
import com.portifolio.FrotaCar.service.VeiculoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/veiculos")
public class VeiculoController {
    @Autowired
    VeiculoService veiculoService;

    @PostMapping
    public VeiculoResponseDTO salvar(@RequestBody @Valid VeiculoRequestDTO dto) {
        return veiculoService.salvar(dto);
    }

    @GetMapping
    public List<VeiculoResponseDTO> listarTodos(){
        return veiculoService.listarTodos();
    }

    @GetMapping("/{id}")
    public VeiculoResponseDTO buscarPorId(@PathVariable Long id){
        return veiculoService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public VeiculoResponseDTO atualizar(@PathVariable Long id, @RequestBody @Valid VeiculoRequestDTO dto){
        return veiculoService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        veiculoService.deletar(id);
    }
}
