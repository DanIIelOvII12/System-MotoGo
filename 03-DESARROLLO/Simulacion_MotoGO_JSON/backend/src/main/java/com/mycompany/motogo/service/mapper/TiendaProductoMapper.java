package com.mycompany.motogo.service.mapper;

import com.mycompany.motogo.domain.Producto;
import com.mycompany.motogo.domain.Tienda;
import com.mycompany.motogo.domain.TiendaProducto;
import com.mycompany.motogo.service.dto.ProductoDTO;
import com.mycompany.motogo.service.dto.TiendaDTO;
import com.mycompany.motogo.service.dto.TiendaProductoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link TiendaProducto} and its DTO {@link TiendaProductoDTO}.
 */
@Mapper(componentModel = "spring")
public interface TiendaProductoMapper extends EntityMapper<TiendaProductoDTO, TiendaProducto> {
    @Mapping(target = "tienda", source = "tienda", qualifiedByName = "tiendaNomTienda")
    @Mapping(target = "producto", source = "producto", qualifiedByName = "productoNombre")
    TiendaProductoDTO toDto(TiendaProducto s);

    @Named("tiendaNomTienda")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nomTienda", source = "nomTienda")
    TiendaDTO toDtoTiendaNomTienda(Tienda tienda);

    @Named("productoNombre")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nombre", source = "nombre")
    ProductoDTO toDtoProductoNombre(Producto producto);
}
