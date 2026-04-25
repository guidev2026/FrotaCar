package com.portifolio.FrotaCar.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record ClienteRequestDTO(
        @NotBlank(message = "Nome não pode estar vazio")
        String nome,

        @NotBlank(message = "Email não pode estar vazio")
        @Email(message = "Formato de email invalido")
        String email,

        @NotBlank(message = "CPF não pode ser vazio")
        String cpf,

        @NotBlank(message = "CNH não pode ser vazio")
        String cnh
) {

}
