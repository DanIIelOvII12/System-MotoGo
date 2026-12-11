package com.mycompany.motogo.service.mapper;

import com.mycompany.motogo.domain.CategoriaEspecifica;
import com.mycompany.motogo.domain.Producto;
import com.mycompany.motogo.service.dto.CategoriaEspecificaDTO;
import com.mycompany.motogo.service.dto.ProductoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Producto} and its DTO {@link ProductoDTO}.
 */
@Mapper(componentModel = "spring")
public interface ProductoMapper extends EntityMapper<ProductoDTO, Producto> {
    @Mapping(target = "categoriaEspecifica", source = "categoriaEspecifica", qualifiedByName = "categoriaEspecificaNombre")
    ProductoDTO toDto(Producto s);

    @Named("categoriaEspecificaNombre")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nombre", source = "nombre")
    CategoriaEspecificaDTO toDtoCategoriaEspecificaNombre(CategoriaEspecifica categoriaEspecifica);
}
