package com.mycompany.motogo.service.mapper;

import com.mycompany.motogo.domain.Departamento;
import com.mycompany.motogo.service.dto.DepartamentoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Departamento} and its DTO {@link DepartamentoDTO}.
 */
@Mapper(componentModel = "spring")
public interface DepartamentoMapper extends EntityMapper<DepartamentoDTO, Departamento> {}
