package com.mycompany.motogo.service.mapper;

import com.mycompany.motogo.domain.Ciudad;
import com.mycompany.motogo.domain.Cliente;
import com.mycompany.motogo.domain.Direccion;
import com.mycompany.motogo.service.dto.CiudadDTO;
import com.mycompany.motogo.service.dto.ClienteDTO;
import com.mycompany.motogo.service.dto.DireccionDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Direccion} and its DTO {@link DireccionDTO}.
 */
@Mapper(componentModel = "spring")
public interface DireccionMapper extends EntityMapper<DireccionDTO, Direccion> {
    @Mapping(target = "cliente", source = "cliente", qualifiedByName = "clienteNumeroDocumento")
    @Mapping(target = "ciudad", source = "ciudad", qualifiedByName = "ciudadNombreCiudad")
    DireccionDTO toDto(Direccion s);

    @Named("clienteNumeroDocumento")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "numeroDocumento", source = "numeroDocumento")
    ClienteDTO toDtoClienteNumeroDocumento(Cliente cliente);

    @Named("ciudadNombreCiudad")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nombreCiudad", source = "nombreCiudad")
    CiudadDTO toDtoCiudadNombreCiudad(Ciudad ciudad);
}
