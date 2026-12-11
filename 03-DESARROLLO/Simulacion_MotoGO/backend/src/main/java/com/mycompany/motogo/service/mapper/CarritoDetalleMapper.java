package com.mycompany.motogo.service.mapper;

import com.mycompany.motogo.domain.Carrito;
import com.mycompany.motogo.domain.CarritoDetalle;
import com.mycompany.motogo.domain.TiendaProducto;
import com.mycompany.motogo.service.dto.CarritoDTO;
import com.mycompany.motogo.service.dto.CarritoDetalleDTO;
import com.mycompany.motogo.service.dto.TiendaProductoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link CarritoDetalle} and its DTO {@link CarritoDetalleDTO}.
 */
@Mapper(componentModel = "spring")
public interface CarritoDetalleMapper extends EntityMapper<CarritoDetalleDTO, CarritoDetalle> {
    @Mapping(target = "tiendaProducto", source = "tiendaProducto", qualifiedByName = "tiendaProductoId")
    @Mapping(target = "carrito", source = "carrito", qualifiedByName = "carritoId")
    CarritoDetalleDTO toDto(CarritoDetalle s);

    @Named("tiendaProductoId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    TiendaProductoDTO toDtoTiendaProductoId(TiendaProducto tiendaProducto);

    @Named("carritoId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    CarritoDTO toDtoCarritoId(Carrito carrito);
}
