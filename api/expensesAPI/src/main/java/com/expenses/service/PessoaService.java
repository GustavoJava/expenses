package com.expenses.service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.expenses.dtos.PessoaDTO;
import com.expenses.exception.RecordNotFoundException;
import com.expenses.mapper.PessoaMapper;
import com.expenses.model.Financeiro;
import com.expenses.model.Pessoa;
import com.expenses.repository.FinanceiroRepository;
import com.expenses.repository.PessoaRepository;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

@Service
public class PessoaService {
	
	@Autowired
	private PessoaRepository pessoaRepository;
//	
	@Autowired
	private FinanceiroRepository financeiroRepository;
//	
	@Autowired
	private PessoaMapper pessoaMapper;
	
	public List<PessoaDTO> findAll() {
		return this.pessoaRepository.findAll()
				   .stream()
		           .sorted(Comparator.comparing(Pessoa::getNome, String.CASE_INSENSITIVE_ORDER))
				   .map(pessoaMapper::toDto)
				   .collect(Collectors.toList());
	 
	}
	
	public PessoaDTO findById(Integer id) {
		return this.pessoaMapper.toDto(this.pessoaRepository.findById(id)
				   .orElseThrow(()-> new RecordNotFoundException(id)));
	}
	
	public PessoaDTO create(@Valid @NotNull PessoaDTO pessoaDTO) {
		return this.pessoaMapper.toDto(this.pessoaRepository.save(this.pessoaMapper.toEntity(pessoaDTO)));
	}
	
//	public PessoaDTO create(@Valid @NotNull PessoaDTO pessoaDTO) {
//	    Pessoa pessoa = this.pessoaMapper.toEntity(pessoaDTO);
//
//	    // Save each new Financeiro entity first, if they are new and not managed
//	    if (pessoa.getFinanceiros() != null) {
//	        List<Financeiro> savedFinanceiros = pessoa.getFinanceiros().stream()
//	            .map(financeiro -> {
//	                // If the financeiro has an ID, it might be an update, otherwise it's new
//	                if (financeiro.getId() == null) {
//	                    financeiro.setPessoa(pessoa); // Still need to set the relationship
//	                    return financeiroRepository.save(financeiro); // Assuming you have a FinanceiroRepository
//	                }
//	                return financeiro; // If it has an ID, assume it's already managed or will be handled differently
//	            })
//	            .collect(Collectors.toList());
//	        pessoa.setFinanceiros(savedFinanceiros);
//	    }
//
//	    Pessoa savedPessoa = this.pessoaRepository.save(pessoa);
//	    return this.pessoaMapper.toDto(savedPessoa);
//	}
	
	public PessoaDTO update(Integer id, PessoaDTO pessoaDTO) {
        return pessoaRepository.findById(id)
                .map(pessoaUpdated -> {
                	pessoaUpdated.setNome(pessoaDTO.nome());
                  	pessoaUpdated.setEmail(pessoaDTO.email());
                  	pessoaUpdated.setCpf(pessoaDTO.cpf());
                  	pessoaUpdated.setDataNasc(pessoaDTO.dataNasc());
                	return this.pessoaMapper.toDto(this.pessoaRepository.save(pessoaUpdated));
                }).orElseThrow(()-> new RecordNotFoundException(id));
    }
	
	public void delete(Integer id) {
		this.pessoaRepository.findById(id)
		    .orElseThrow(()-> new RecordNotFoundException(id));
		this.pessoaRepository.deleteById(id);
	}

}
