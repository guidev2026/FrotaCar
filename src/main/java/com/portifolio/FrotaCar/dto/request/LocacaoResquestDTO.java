package com.portifolio.FrotaCar.dto.request;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record LocacaoResquestDTO(
        @NotNull
        Long clienteId,

        @NotNull
        Long veiculoId,

        @NotNull
        @FutureOrPresent(message = "A data de retirada não pode estar no passado")
        LocalDate dataRetirada,

        @NotNull
        @Future(message = "A data de devolução deve ser uma data futura")
        LocalDate dataDevolucao
) {
}
