package com.expenses.dtos;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;

public record FinanceiroDTO(
		Integer id,
		@NotBlank(message = "Nome deve ser obrigatório") String descricao,
		@NotBlank(message = "Tipo deve ser obrigatório") String tipo,
		@NotBlank(message = "Valor deve ser obrigatório") BigDecimal valor,
		@NotBlank(message = "Data deve ser obrigatório") LocalDate data,
		@NotBlank(message = "Referência deve ser obrigatório") String refmesano
		) {

}
