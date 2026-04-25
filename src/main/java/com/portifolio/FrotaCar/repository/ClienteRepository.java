package com.portifolio.FrotaCar.repository;

import com.portifolio.FrotaCar.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

}
