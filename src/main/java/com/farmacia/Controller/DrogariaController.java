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

import com.farmacia.Entity.Drogaria;
import com.farmacia.Service.DrogariaService;


@RestController
@RequestMapping("/drogaria")
public class DrogariaController {
	
	private final DrogariaService drogariaService;
	
	public DrogariaController (DrogariaService drogariaService) {
		this.drogariaService = drogariaService;
		
	}
	
	@GetMapping("/")
	public ResponseEntity<List<Drogaria>> getAllDrogaria() {
		List<Drogaria> drogarias = drogariaService.getAllDrogaria();
		return ResponseEntity.ok(drogarias);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Drogaria> getDrogariaById(@PathVariable Long id) {
		Drogaria drogaria = drogariaService.getDrogariaById(id);
		if (drogaria != null) {
			return ResponseEntity.ok(drogaria);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@PostMapping("/")
	public ResponseEntity<Drogaria> criarDrogaria(@RequestBody Drogaria drogaria) {
		Drogaria criarDrogaria = drogariaService.saveDrogaria(drogaria);
		return ResponseEntity.status(HttpStatus.CREATED).body(criarDrogaria);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Drogaria> alteraDrogaria(@PathVariable Long id,
			@RequestBody Drogaria drogaria) {
		Drogaria alteraDrogaria = drogariaService.alteraDrogaria(id, drogaria);
		if(alteraDrogaria != null) {
			return ResponseEntity.ok(alteraDrogaria);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteDrogaria (@PathVariable Long id) {
		boolean deleted = drogariaService.deleteDrogaria(id);
		if(deleted) {
			return ResponseEntity.ok().body("Drogaria apagada com sucesso!");
		} else {
			return ResponseEntity.notFound().build();
		}
	}

}

