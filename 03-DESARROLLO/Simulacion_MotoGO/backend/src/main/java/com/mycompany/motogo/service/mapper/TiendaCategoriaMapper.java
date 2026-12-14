package com.mycompany.motogo.service.mapper;

import com.mycompany.motogo.domain.CategoriaProducto;
import com.mycompany.motogo.domain.Tienda;
import com.mycompany.motogo.domain.TiendaCategoria;
import com.mycompany.motogo.service.dto.CategoriaProductoDTO;
import com.mycompany.motogo.service.dto.TiendaCategoriaDTO;
import com.mycompany.motogo.service.dto.TiendaDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link TiendaCategoria} and its DTO {@link TiendaCategoriaDTO}.
 */
@Mapper(componentModel = "spring")
public interface TiendaCategoriaMapper extends EntityMapper<TiendaCategoriaDTO, TiendaCategoria> {
    @Mapping(target = "tienda", source = "tienda", qualifiedByName = "tiendaId")
    @Mapping(target = "categoriaProducto", source = "categoriaProducto", qualifiedByName = "categoriaProductoId")
    TiendaCategoriaDTO toDto(TiendaCategoria s);

    @Named("tiendaId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    TiendaDTO toDtoTiendaId(Tienda tienda);

    @Named("categoriaProductoId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    CategoriaProductoDTO toDtoCategoriaProductoId(CategoriaProducto categoriaProducto);
}
