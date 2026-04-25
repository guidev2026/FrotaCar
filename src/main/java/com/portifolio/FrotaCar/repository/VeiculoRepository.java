package com.portifolio.FrotaCar.repository;

import com.portifolio.FrotaCar.model.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {
}