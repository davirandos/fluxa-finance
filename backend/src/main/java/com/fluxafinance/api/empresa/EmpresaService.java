package com.fluxafinance.api.empresa;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

@Service
public class EmpresaService {
    private final EmpresaMapper empresaMapper;
    private final EmpresaRepository empresaRepository;

    public EmpresaService(EmpresaMapper empresaMapper, EmpresaRepository empresaRepository) {
        this.empresaMapper = empresaMapper;
        this.empresaRepository = empresaRepository;
    }

    @Transactional 
    public EmpresaResponseDTO cadastrar(EmpresaRequestDTO empresaRequest) {
        if(empresaRepository.existsByNome(empresaRequest.getNome())) {
            throw new RuntimeException("Nome de empresa já existente.");
        }

        if(empresaRepository.existsByCNPJ(empresaRequest.getCNPJ())) {
            throw new RuntimeException("CNPJ já cadastrado.");
        }

        Empresa empresa = empresaMapper.toEntity(empresaRequest);
        Empresa empresaSalva = empresaRepository.save(empresa);

        return empresaMapper.toResponse(empresaSalva);
    }
}
