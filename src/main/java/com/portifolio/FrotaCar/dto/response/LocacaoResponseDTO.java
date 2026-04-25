package com.portifolio.FrotaCar.dto.response;

import java.time.LocalDate;

public record LocacaoResponseDTO(
        Long id,
        Long clienteId,
        Long veiculoId,
        LocalDate dataRetirada,
        LocalDate dataDevolucao
) {
}
