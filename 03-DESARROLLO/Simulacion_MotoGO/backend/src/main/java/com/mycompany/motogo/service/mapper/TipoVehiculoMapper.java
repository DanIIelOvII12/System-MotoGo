package com.mycompany.motogo.service.mapper;

import com.mycompany.motogo.domain.TipoVehiculo;
import com.mycompany.motogo.service.dto.TipoVehiculoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link TipoVehiculo} and its DTO {@link TipoVehiculoDTO}.
 */
@Mapper(componentModel = "spring")
public interface TipoVehiculoMapper extends EntityMapper<TipoVehiculoDTO, TipoVehiculo> {}
