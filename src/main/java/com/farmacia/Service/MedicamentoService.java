package com.farmacia.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.farmacia.Entity.Medicamento;
import com.farmacia.Repository.MedicamentoRepository;

@Service
public class MedicamentoService {
	
	private final MedicamentoRepository medicamentoRepository;
	
	public MedicamentoService (MedicamentoRepository medicamentoRepository) {
		this.medicamentoRepository = medicamentoRepository;
	}
	
	public Medicamento saveMedicamento (Medicamento medicamento) {
		return medicamentoRepository.save(medicamento);
	}
	
	public Medicamento getMedicamentoById(Long id) {
		return medicamentoRepository.findById(id).orElse(null);
	}
	
	public List<Medicamento> getAllMedicamento() {
		return medicamentoRepository.findAll();
	}
	
	public Medicamento alteraMedicamento (Long id, Medicamento alteraMedicamento) {
		Optional<Medicamento> existeMedicamento = medicamentoRepository.findById(id);
		if (existeMedicamento.isPresent()) {
			alteraMedicamento.setId(id);
			return medicamentoRepository.save(alteraMedicamento);
		}
		else {
			return null;
		}
	}
	
	public boolean deleteMedicamento (Long id) {
		Optional<Medicamento> existeMedicamento = medicamentoRepository.findById(id);
		if (existeMedicamento.isPresent()) {
			medicamentoRepository.deleteById(id);
			return true;
		} else {
			return false;
		}
	}

}
