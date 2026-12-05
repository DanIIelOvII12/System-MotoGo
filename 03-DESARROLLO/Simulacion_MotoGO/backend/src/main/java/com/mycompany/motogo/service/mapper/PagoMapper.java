package com.mycompany.motogo.service.mapper;

import com.mycompany.motogo.domain.MetodoPago;
import com.mycompany.motogo.domain.Pago;
import com.mycompany.motogo.domain.Pedido;
import com.mycompany.motogo.service.dto.MetodoPagoDTO;
import com.mycompany.motogo.service.dto.PagoDTO;
import com.mycompany.motogo.service.dto.PedidoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Pago} and its DTO {@link PagoDTO}.
 */
@Mapper(componentModel = "spring")
public interface PagoMapper extends EntityMapper<PagoDTO, Pago> {
    @Mapping(target = "pedido", source = "pedido", qualifiedByName = "pedidoEstado")
    @Mapping(target = "metodoPago", source = "metodoPago", qualifiedByName = "metodoPagoNombre")
    PagoDTO toDto(Pago s);

    @Named("pedidoEstado")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "estado", source = "estado")
    PedidoDTO toDtoPedidoEstado(Pedido pedido);

    @Named("metodoPagoNombre")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nombre", source = "nombre")
    MetodoPagoDTO toDtoMetodoPagoNombre(MetodoPago metodoPago);
}
