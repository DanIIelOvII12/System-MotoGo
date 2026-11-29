package com.mycompany.motogo.service.mapper;

import com.mycompany.motogo.domain.Factura;
import com.mycompany.motogo.domain.Pedido;
import com.mycompany.motogo.service.dto.FacturaDTO;
import com.mycompany.motogo.service.dto.PedidoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Factura} and its DTO {@link FacturaDTO}.
 */
@Mapper(componentModel = "spring")
public interface FacturaMapper extends EntityMapper<FacturaDTO, Factura> {
    @Mapping(target = "pedido", source = "pedido", qualifiedByName = "pedidoEstado")
    FacturaDTO toDto(Factura s);

    @Named("pedidoEstado")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "estado", source = "estado")
    PedidoDTO toDtoPedidoEstado(Pedido pedido);
}
