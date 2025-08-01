package com.expenses;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.expenses.model.Financeiro;
import com.expenses.model.Pessoa;
import com.expenses.repository.PessoaRepository;

@SpringBootApplication
public class ExpensesApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(ExpensesApiApplication.class, args);
	}
	
	@Bean
	CommandLineRunner initDatabase(PessoaRepository pessoaRepository) {
		return args ->{
			
			pessoaRepository.deleteAll();
		
			int i = 0;
			String cpf = "611.023.600-40";
			Pessoa pessoa1 = new Pessoa();
			pessoa1.setNome("Mary");
			pessoa1.setEmail("mary"+(i+1)+"@gmail.com");
			pessoa1.setCpf(cpf);
			pessoa1.setDataNasc(LocalDate.now());
			
			Financeiro financeiro1 = new Financeiro();
			financeiro1.setDescricao("Pagamento condominio");
			financeiro1.setTipo("DESPESA");
			financeiro1.setValor(new BigDecimal("225.40"));
			financeiro1.setRefmesano("JAN/2025");
			financeiro1.setData(LocalDate.now());
			financeiro1.setPessoa(pessoa1);
			
			pessoa1.getFinanceiros().add(financeiro1);
			
			Financeiro financeiro2 = new Financeiro();
			financeiro2.setDescricao("pagamento tim brazil");
			financeiro2.setTipo("DESPESA");
			financeiro2.setValor(new BigDecimal("70.99"));
			financeiro2.setRefmesano("FEV/2025");
			financeiro2.setData(LocalDate.now());
			financeiro2.setPessoa(pessoa1);
			
			pessoa1.getFinanceiros().add(financeiro2);
			
			Financeiro financeiro3 = new Financeiro();
			financeiro3.setDescricao("Recebimento PIX");
			financeiro3.setTipo("RECEITA");
			financeiro3.setValor(new BigDecimal("180.99"));
			financeiro3.setRefmesano("JUN/2025");
			financeiro3.setData(LocalDate.now());
			financeiro3.setPessoa(pessoa1);
			
			pessoa1.getFinanceiros().add(financeiro3);
				
			pessoaRepository.save(pessoa1);
			
		};
		
	}
	
	

}
