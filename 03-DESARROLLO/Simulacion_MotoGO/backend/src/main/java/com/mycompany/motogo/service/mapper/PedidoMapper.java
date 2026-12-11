package com.mycompany.motogo.service.mapper;

import com.mycompany.motogo.domain.CarritoDetalle;
import com.mycompany.motogo.domain.Cliente;
import com.mycompany.motogo.domain.Direccion;
import com.mycompany.motogo.domain.Pedido;
import com.mycompany.motogo.service.dto.CarritoDetalleDTO;
import com.mycompany.motogo.service.dto.ClienteDTO;
import com.mycompany.motogo.service.dto.DireccionDTO;
import com.mycompany.motogo.service.dto.PedidoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Pedido} and its DTO {@link PedidoDTO}.
 */
@Mapper(componentModel = "spring")
public interface PedidoMapper extends EntityMapper<PedidoDTO, Pedido> {
    @Mapping(target = "cliente", source = "cliente", qualifiedByName = "clienteNumeroDocumento")
    @Mapping(target = "direccion", source = "direccion", qualifiedByName = "direccionDireccion")
    @Mapping(target = "carritoDetalle", source = "carritoDetalle", qualifiedByName = "carritoDetalleSubtotal")
    PedidoDTO toDto(Pedido s);

    @Named("clienteNumeroDocumento")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "numeroDocumento", source = "numeroDocumento")
    ClienteDTO toDtoClienteNumeroDocumento(Cliente cliente);

    @Named("direccionDireccion")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "direccion", source = "direccion")
    DireccionDTO toDtoDireccionDireccion(Direccion direccion);

    @Named("carritoDetalleSubtotal")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "subtotal", source = "subtotal")
    CarritoDetalleDTO toDtoCarritoDetalleSubtotal(CarritoDetalle carritoDetalle);
}
