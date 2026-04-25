package com.portifolio.FrotaCar.controller;

import com.portifolio.FrotaCar.dto.request.LocacaoResquestDTO;
import com.portifolio.FrotaCar.dto.response.LocacaoResponseDTO;
import com.portifolio.FrotaCar.service.LocacaoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/locacao")
public class LocacaoController {
    @Autowired
    LocacaoService locacaoService;

    @PostMapping
    public LocacaoResponseDTO salvar(@RequestBody @Valid LocacaoResquestDTO dto){
        return locacaoService.salvar(dto);
    }

    @GetMapping
    public List<LocacaoResponseDTO> listarTodos(){
        return locacaoService.listarTodos();
    }

    @GetMapping("/{id}")
    public LocacaoResponseDTO buscarPorId(@PathVariable Long id){
        return locacaoService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public LocacaoResponseDTO atualizar(@PathVariable Long id, @RequestBody @Valid LocacaoResquestDTO dto){
        return locacaoService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        locacaoService.deletar(id);
    }
}
