package com.expenses.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Pessoa {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@NotNull
	@Column(name = "nome")
	private String nome;
	
	@NotNull
	@Column(name = "email", length = 30)
	private String email;
	
	@NotNull
	@Column(name = "cpf", length = 20)
	private String cpf;
	
	@NotNull
	@Column(name = "dataNasc")
	@JsonFormat(pattern = "dd/MM/yyyy")
	private LocalDate dataNasc;

   @OneToMany(mappedBy = "pessoa", cascade = CascadeType.ALL, orphanRemoval = true)
   // @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true) // Or CascadeType.PERSIST if you only want to persist new ones

	private List<Financeiro> financeiros = new ArrayList<Financeiro>();

}
