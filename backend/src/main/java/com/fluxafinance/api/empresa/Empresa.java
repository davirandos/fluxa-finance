package com.fluxafinance.api.empresa;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

@Entity
@Table(name = "empresa")
public class Empresa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank (message = "O nome da empresa é obrigatório")
    @Column (nullable = false, length = 150)
    private String nome;

    @NotBlank (message = "O CNPJ da empresa é obrigatório")
    @Column (nullable = false, length = 14, unique = true)
    private String cnpj;

    @NotBlank (message = "O endereço da empresa é obrigatório")
    @Column (nullable = false)
    private String endereco_empresa;

    @Column (nullable = false)
    private boolean ativo = true;

    @Column (nullable = false, updatable = false)
    private LocalDate data_cadastro = LocalDate.now();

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
        return cnpj;
    }

    public void setCNPJ(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getEndereco_empresa() {
        return endereco_empresa;
    }

    public void setEndereco_empresa(String endereco_empresa) {
        this.endereco_empresa = endereco_empresa;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public LocalDate getData_cadastro() {
        return data_cadastro;
    }

    public void setData_cadastro(LocalDate data_cadastro) {
        this.data_cadastro = data_cadastro;
    }

    
}
