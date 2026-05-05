package com.farmacia.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.farmacia.Entity.Medicamento;

public interface MedicamentoRepository extends JpaRepository<Medicamento, Long>{

}
