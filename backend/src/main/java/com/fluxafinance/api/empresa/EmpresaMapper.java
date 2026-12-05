package com.fluxafinance.api.empresa;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EmpresaMapper {
    Empresa toEntity(EmpresaRequestDTO empresaRequest);
    EmpresaResponseDTO toResponse(Empresa empresa);
}
