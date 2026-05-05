package com.farmacia.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.farmacia.Entity.Farmaceutico;
import com.farmacia.Service.FarmaceuticoService;


@RestController
@RequestMapping("/farmaceutico")
public class FarmaceuticoController {
	
	private final FarmaceuticoService farmaceuticoService;
	
	public FarmaceuticoController (FarmaceuticoService farmaceuticoService) {
		this.farmaceuticoService = farmaceuticoService;
		
	}
	
	@GetMapping("/")
	public ResponseEntity<List<Farmaceutico>> getAllFarmaceutico() {
		List<Farmaceutico> farmaceuticos = farmaceuticoService.getAllFarmaceutico();
		return ResponseEntity.ok(farmaceuticos);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Farmaceutico> getFarmaceuticoById(@PathVariable Long id) {
		Farmaceutico farmaceutico = farmaceuticoService.getFarmaceuticoById(id);
		if (farmaceutico != null) {
			return ResponseEntity.ok(farmaceutico);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@PostMapping("/")
	public ResponseEntity<Farmaceutico> criarFarmaceutico(@RequestBody Farmaceutico farmaceutico) {
		Farmaceutico criarFarmaceutico = farmaceuticoService.saveFarmaceutico(farmaceutico);
		return ResponseEntity.status(HttpStatus.CREATED).body(criarFarmaceutico);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Farmaceutico> alteraFarmaceutico(@PathVariable Long id,
			@RequestBody Farmaceutico farmaceutico) {
		Farmaceutico alteraFarmaceutico = farmaceuticoService.alteraFarmaceutico(id, farmaceutico);
		if(alteraFarmaceutico != null) {
			return ResponseEntity.ok(alteraFarmaceutico);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteFarmaceutico (@PathVariable Long id) {
		boolean deleted = farmaceuticoService.deleteFarmaceutico(id);
		if(deleted) {
			return ResponseEntity.ok().body("Farmacêutico apagado com sucesso!");
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}
