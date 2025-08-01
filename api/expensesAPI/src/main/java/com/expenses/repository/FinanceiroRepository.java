package com.expenses.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.expenses.model.Financeiro;

@Repository
public interface FinanceiroRepository extends JpaRepository<Financeiro, Integer>{

}
