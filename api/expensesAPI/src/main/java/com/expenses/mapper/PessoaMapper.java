package com.expenses.mapper;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.expenses.dtos.FinanceiroDTO;
import com.expenses.dtos.PessoaDTO;
import com.expenses.model.Financeiro;
import com.expenses.model.Pessoa;

@Component
public class PessoaMapper {

	public PessoaDTO toDto(Pessoa pessoa) {
		if(Objects.isNull(pessoa)) {
			return null;
		}
		List<FinanceiroDTO> financeiros = pessoa.getFinanceiros()
				.stream()
				.map(financeiro -> new FinanceiroDTO(financeiro.getId(),
													 financeiro.getDescricao(),
													 financeiro.getTipo(), 
													 financeiro.getValor(), 
													 financeiro.getData(),
													 financeiro.getRefmesano())).collect(Collectors.toList());
		
		return new PessoaDTO(pessoa.getId(), pessoa.getNome(), pessoa.getEmail(), pessoa.getCpf(), pessoa.getDataNasc(), financeiros);
		
	}

	public Pessoa toEntity(PessoaDTO pessoaDTO) {
		
		if (Objects.isNull(pessoaDTO)) {
			return null;
		}
		
		Pessoa pessoa = new Pessoa(); 
		List<Financeiro> financeiros = pessoaDTO.financeiros().stream().map(financeiroDTO -> {
					var financeiro = new Financeiro();
					financeiro.setId(financeiroDTO.id());
					financeiro.setDescricao(financeiroDTO.descricao());
					financeiro.setTipo(financeiroDTO.tipo());
					financeiro.setValor(financeiroDTO.valor());
					financeiro.setData(financeiroDTO.data());
					financeiro.setRefmesano(financeiroDTO.refmesano());
					return financeiro;
					}).collect(Collectors.toList());
		
				pessoa.setFinanceiros(financeiros);
		
		
		return new Pessoa(pessoaDTO.id(), pessoaDTO.nome(), pessoaDTO.email(), pessoaDTO.cpf(), pessoaDTO.dataNasc(), pessoa.getFinanceiros());

	}
	
//	public Pessoa toEntity(PessoaDTO pessoaDTO) {
//	    if (Objects.isNull(pessoaDTO)) {
//	        return null;
//	    }
//
//	    Pessoa pessoa = new Pessoa();
//	    pessoa.setId(pessoaDTO.id()); // Set ID if you're handling updates
//	    pessoa.setNome(pessoaDTO.nome());
//	    pessoa.setEmail(pessoaDTO.email());
//	    pessoa.setCpf(pessoaDTO.cpf());
//	    pessoa.setDataNasc(pessoaDTO.dataNasc());
//
//	    if (pessoaDTO.financeiros() != null) {
//	        List<Financeiro> financeiros = pessoaDTO.financeiros().stream().map(financeiroDTO -> {
//	            var financeiro = new Financeiro();
//	            financeiro.setId(financeiroDTO.id());
//	            financeiro.setDescricao(financeiroDTO.descricao());
//	            financeiro.setTipo(financeiroDTO.tipo());
//	            financeiro.setValor(financeiroDTO.valor());
//	            financeiro.setData(financeiroDTO.data());
//	            financeiro.setRefmesano(financeiroDTO.refmesano());
//	            financeiro.setPessoa(pessoa); // Crucial for establishing the relationship from the child side
//	            return financeiro;
//	        }).collect(Collectors.toList());
//	        pessoa.setFinanceiros(financeiros);
//	    }
//
//	    return pessoa;
//	}

}
