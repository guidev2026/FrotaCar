package com.portifolio.FrotaCar.dto.response;

public record ClienteResponseDTO (
     Long id,
     String nome,
     String email,
     String cpf,
     String cnh
){
}
