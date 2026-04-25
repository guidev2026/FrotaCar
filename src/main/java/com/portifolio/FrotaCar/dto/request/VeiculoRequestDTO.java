package com.portifolio.FrotaCar.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record VeiculoRequestDTO (
        @NotBlank(message = "Placa não pode estar vazia")
        String placa,

        @NotBlank(message = "Marca não pode estar vazia")
        String marca,

        @NotBlank(message = "Modelo não pode estar vazio")
        String modelo,

        @NotNull(message = "Ano não pode estar vazio")
        Integer ano
){
}
