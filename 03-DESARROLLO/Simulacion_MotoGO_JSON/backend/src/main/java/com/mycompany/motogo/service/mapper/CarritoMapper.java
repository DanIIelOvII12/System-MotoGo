package com.mycompany.motogo.service.mapper;

import com.mycompany.motogo.domain.Carrito;
import com.mycompany.motogo.domain.Cliente;
import com.mycompany.motogo.service.dto.CarritoDTO;
import com.mycompany.motogo.service.dto.ClienteDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Carrito} and its DTO {@link CarritoDTO}.
 */
@Mapper(componentModel = "spring")
public interface CarritoMapper extends EntityMapper<CarritoDTO, Carrito> {
    @Mapping(target = "cliente", source = "cliente", qualifiedByName = "clienteNumeroDocumento")
    CarritoDTO toDto(Carrito s);

    @Named("clienteNumeroDocumento")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "numeroDocumento", source = "numeroDocumento")
    ClienteDTO toDtoClienteNumeroDocumento(Cliente cliente);
}
