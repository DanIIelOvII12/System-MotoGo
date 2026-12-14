package com.mycompany.motogo.service.mapper;

import com.mycompany.motogo.domain.Cliente;
import com.mycompany.motogo.domain.Tienda;
import com.mycompany.motogo.service.dto.ClienteDTO;
import com.mycompany.motogo.service.dto.TiendaDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Tienda} and its DTO {@link TiendaDTO}.
 */
@Mapper(componentModel = "spring")
public interface TiendaMapper extends EntityMapper<TiendaDTO, Tienda> {
    @Mapping(target = "cliente", source = "cliente", qualifiedByName = "clienteNumeroDocumento")
    TiendaDTO toDto(Tienda s);

    @Named("clienteNumeroDocumento")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "numeroDocumento", source = "numeroDocumento")
    ClienteDTO toDtoClienteNumeroDocumento(Cliente cliente);
}
