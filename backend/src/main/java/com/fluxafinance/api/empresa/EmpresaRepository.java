package com.fluxafinance.api.empresa;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpresaRepository extends JpaRepository<Empresa, Long> {
    boolean existsByNome(String nome);
    boolean existsByCNPJ(String CNPJ);
    
}
