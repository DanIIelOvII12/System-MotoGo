package com.mycompany.motogo.service.mapper;

import com.mycompany.motogo.domain.Cliente;
import com.mycompany.motogo.domain.Repartidor;
import com.mycompany.motogo.service.dto.ClienteDTO;
import com.mycompany.motogo.service.dto.RepartidorDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Repartidor} and its DTO {@link RepartidorDTO}.
 */
@Mapper(componentModel = "spring")
public interface RepartidorMapper extends EntityMapper<RepartidorDTO, Repartidor> {
    @Mapping(target = "cliente", source = "cliente", qualifiedByName = "clienteNumeroDocumento")
    RepartidorDTO toDto(Repartidor s);

    @Named("clienteNumeroDocumento")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "numeroDocumento", source = "numeroDocumento")
    ClienteDTO toDtoClienteNumeroDocumento(Cliente cliente);
}
