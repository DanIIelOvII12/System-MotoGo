package com.mycompany.motogo.service.mapper;

import com.mycompany.motogo.domain.Cliente;
import com.mycompany.motogo.domain.TipoDocumento;
import com.mycompany.motogo.domain.User;
import com.mycompany.motogo.service.dto.ClienteDTO;
import com.mycompany.motogo.service.dto.TipoDocumentoDTO;
import com.mycompany.motogo.service.dto.UserDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Cliente} and its DTO {@link ClienteDTO}.
 */
@Mapper(componentModel = "spring")
public interface ClienteMapper extends EntityMapper<ClienteDTO, Cliente> {
    @Mapping(target = "user", source = "user", qualifiedByName = "userLogin")
    @Mapping(target = "tipoDocumento", source = "tipoDocumento", qualifiedByName = "tipoDocumentoNombre")
    ClienteDTO toDto(Cliente s);

    @Named("userLogin")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "login", source = "login")
    UserDTO toDtoUserLogin(User user);

    @Named("tipoDocumentoNombre")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nombre", source = "nombre")
    TipoDocumentoDTO toDtoTipoDocumentoNombre(TipoDocumento tipoDocumento);
}
