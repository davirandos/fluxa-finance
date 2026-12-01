package com.fluxafinance.api.empresa;

import org.hibernate.validator.constraints.br.CNPJ;

import jakarta.validation.constraints.NotBlank;

public class EmpresaRequestDTO {
    @NotBlank (message = "O nome da empresa é obrigatório")
    private String nome;

    @NotBlank (message = "O CNPJ da empresa é obrigatório")
    @CNPJ (message = "O CNPJ informado é inválido")
    private String CNPJ;

    @NotBlank (message = "O endereço da empresa é obrigatório")
    private String endereco_empresa;

    public EmpresaRequestDTO(
        String nome, 
        String CNPJ, 
        String endereco_empresa) {
            
        this.nome = nome;
        this.CNPJ = CNPJ;
        this.endereco_empresa = endereco_empresa;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCNPJ() {
        return CNPJ;
    }

    public void setCNPJ(String CNPJ) {
        this.CNPJ = CNPJ;
    }

    public String getEndereco_empresa() {
        return endereco_empresa;
    }

    public void setEndereco_empresa(String endereco_empresa) {
        this.endereco_empresa = endereco_empresa;
    }

}
