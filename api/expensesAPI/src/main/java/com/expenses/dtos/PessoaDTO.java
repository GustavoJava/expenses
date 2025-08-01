package com.expenses.dtos;

import java.time.LocalDate;
import java.util.List;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record PessoaDTO(
		Integer id,
		@NotBlank(message = "Nome deve ser obrigatório") String nome, 
		@Email(message = "Email inválido") 
		@NotBlank(message = "Email deve ser obrigatório") String email, 
		@NotBlank(message = "CPF deve ser obrigatório") String cpf,
		LocalDate dataNasc,
		List<FinanceiroDTO> financeiros) {
}

