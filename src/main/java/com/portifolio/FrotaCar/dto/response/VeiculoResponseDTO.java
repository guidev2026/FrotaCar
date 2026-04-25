package com.portifolio.FrotaCar.dto.response;

public record VeiculoResponseDTO(
        Long id,
        String placa,
        String marca,
        String modelo,
        Integer ano
) {
}
