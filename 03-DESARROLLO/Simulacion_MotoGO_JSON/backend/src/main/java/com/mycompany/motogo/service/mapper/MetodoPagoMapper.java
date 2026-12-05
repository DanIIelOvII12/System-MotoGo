package com.mycompany.motogo.service.mapper;

import com.mycompany.motogo.domain.MetodoPago;
import com.mycompany.motogo.service.dto.MetodoPagoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MetodoPago} and its DTO {@link MetodoPagoDTO}.
 */
@Mapper(componentModel = "spring")
public interface MetodoPagoMapper extends EntityMapper<MetodoPagoDTO, MetodoPago> {}
