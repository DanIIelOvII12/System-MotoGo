package com.mycompany.motogo.service.mapper;

import com.mycompany.motogo.domain.MarcaMoto;
import com.mycompany.motogo.domain.ModeloMoto;
import com.mycompany.motogo.service.dto.MarcaMotoDTO;
import com.mycompany.motogo.service.dto.ModeloMotoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ModeloMoto} and its DTO {@link ModeloMotoDTO}.
 */
@Mapper(componentModel = "spring")
public interface ModeloMotoMapper extends EntityMapper<ModeloMotoDTO, ModeloMoto> {
    @Mapping(target = "marcaMoto", source = "marcaMoto", qualifiedByName = "marcaMotoNombre")
    ModeloMotoDTO toDto(ModeloMoto s);

    @Named("marcaMotoNombre")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nombre", source = "nombre")
    MarcaMotoDTO toDtoMarcaMotoNombre(MarcaMoto marcaMoto);
}
