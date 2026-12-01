package com.fluxafinance.api.empresa;

public class EmpresaResponseDTO {
    private Long id;
    private String nome;
    private String CNPJ;
    private String endereco_empresa;
    
    public EmpresaResponseDTO(String nome, String CNPJ, String endereco_empresa) {
        this.nome = nome;
        this.CNPJ = CNPJ;
        this.endereco_empresa = endereco_empresa;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
