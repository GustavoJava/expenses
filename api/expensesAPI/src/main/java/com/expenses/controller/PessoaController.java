package com.expenses.controller;

import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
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

import com.expenses.dtos.PessoaDTO;
import com.expenses.service.PessoaService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

@RestController
@RequestMapping("/api/pessoas")
public class PessoaController {
	
	@Autowired
	private PessoaService pessoaService;
	
	@GetMapping
    public ResponseEntity<List<PessoaDTO>> findAll() {
        List<PessoaDTO> pessoas = pessoaService.findAll();
        return ResponseEntity.ok(pessoas); 
    }
	
	@GetMapping("/{id}")
    public ResponseEntity<PessoaDTO> findById(@PathVariable Integer id) {
        PessoaDTO pessoaEncontrada = pessoaService.findById(id);
        return ResponseEntity.ok(pessoaEncontrada); 
    }
	
	@PostMapping
    public ResponseEntity<PessoaDTO> create(@RequestBody @Valid @NotNull PessoaDTO pessoaDTO) {
        PessoaDTO pessoaSaved = pessoaService.create(pessoaDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(pessoaSaved);
    }
	
	@PutMapping("/{id}")
    public ResponseEntity<PessoaDTO> update(@PathVariable Integer id, @RequestBody @Valid @NotNull PessoaDTO pessoaDTO) {
        PessoaDTO updated = pessoaService.update(id, pessoaDTO);
        if (Objects.nonNull(updated)) {
            return new ResponseEntity<>(updated, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Integer id) {
		this.pessoaService.delete(id);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}
	
}
