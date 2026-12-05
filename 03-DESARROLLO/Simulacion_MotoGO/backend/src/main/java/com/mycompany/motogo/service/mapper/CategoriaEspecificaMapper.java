package com.mycompany.motogo.service.mapper;

import com.mycompany.motogo.domain.CategoriaEspecifica;
import com.mycompany.motogo.domain.CategoriaProducto;
import com.mycompany.motogo.service.dto.CategoriaEspecificaDTO;
import com.mycompany.motogo.service.dto.CategoriaProductoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link CategoriaEspecifica} and its DTO {@link CategoriaEspecificaDTO}.
 */
@Mapper(componentModel = "spring")
public interface CategoriaEspecificaMapper extends EntityMapper<CategoriaEspecificaDTO, CategoriaEspecifica> {
    @Mapping(target = "categoriaProducto", source = "categoriaProducto", qualifiedByName = "categoriaProductoNombre")
    CategoriaEspecificaDTO toDto(CategoriaEspecifica s);

    @Named("categoriaProductoNombre")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nombre", source = "nombre")
    CategoriaProductoDTO toDtoCategoriaProductoNombre(CategoriaProducto categoriaProducto);
}
