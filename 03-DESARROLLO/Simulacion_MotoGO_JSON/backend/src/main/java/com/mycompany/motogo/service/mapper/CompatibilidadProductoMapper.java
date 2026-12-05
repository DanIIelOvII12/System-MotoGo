package com.mycompany.motogo.service.mapper;

import com.mycompany.motogo.domain.CompatibilidadProducto;
import com.mycompany.motogo.domain.ModeloMoto;
import com.mycompany.motogo.domain.Producto;
import com.mycompany.motogo.service.dto.CompatibilidadProductoDTO;
import com.mycompany.motogo.service.dto.ModeloMotoDTO;
import com.mycompany.motogo.service.dto.ProductoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link CompatibilidadProducto} and its DTO {@link CompatibilidadProductoDTO}.
 */
@Mapper(componentModel = "spring")
public interface CompatibilidadProductoMapper extends EntityMapper<CompatibilidadProductoDTO, CompatibilidadProducto> {
    @Mapping(target = "producto", source = "producto", qualifiedByName = "productoId")
    @Mapping(target = "modeloMoto", source = "modeloMoto", qualifiedByName = "modeloMotoId")
    CompatibilidadProductoDTO toDto(CompatibilidadProducto s);

    @Named("productoId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ProductoDTO toDtoProductoId(Producto producto);

    @Named("modeloMotoId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ModeloMotoDTO toDtoModeloMotoId(ModeloMoto modeloMoto);
}
