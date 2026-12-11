package com.mycompany.motogo.service.mapper;

import com.mycompany.motogo.domain.Repartidor;
import com.mycompany.motogo.domain.TipoVehiculo;
import com.mycompany.motogo.domain.Vehiculo;
import com.mycompany.motogo.service.dto.RepartidorDTO;
import com.mycompany.motogo.service.dto.TipoVehiculoDTO;
import com.mycompany.motogo.service.dto.VehiculoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Vehiculo} and its DTO {@link VehiculoDTO}.
 */
@Mapper(componentModel = "spring")
public interface VehiculoMapper extends EntityMapper<VehiculoDTO, Vehiculo> {
    @Mapping(target = "repartidor", source = "repartidor", qualifiedByName = "repartidorNumLicencia")
    @Mapping(target = "tipoVehiculo", source = "tipoVehiculo", qualifiedByName = "tipoVehiculoNomVehiculo")
    VehiculoDTO toDto(Vehiculo s);

    @Named("repartidorNumLicencia")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "numLicencia", source = "numLicencia")
    RepartidorDTO toDtoRepartidorNumLicencia(Repartidor repartidor);

    @Named("tipoVehiculoNomVehiculo")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nomVehiculo", source = "nomVehiculo")
    TipoVehiculoDTO toDtoTipoVehiculoNomVehiculo(TipoVehiculo tipoVehiculo);
}
