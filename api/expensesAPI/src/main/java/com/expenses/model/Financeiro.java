package com.expenses.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Financeiro {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@NotNull
	@Column(name = "descricao")
	private String descricao;
	
	@NotNull
	@Column(name = "tipo", length = 15)
	private String tipo;
	
	@NotNull
	@Column(name = "valor")
	private BigDecimal valor;
	
	@NotNull
	@Column(name = "data")
	private LocalDate data;
	
	@NotNull
	@Column(name = "refmesano", length = 20)
	private String refmesano;
	
	//@NotNull
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "pessoaid")
	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
//	
//	@ManyToOne
//    @JoinColumn(name = "pessoaid") 
	private Pessoa pessoa;

}
