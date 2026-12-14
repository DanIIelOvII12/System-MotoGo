package com.mycompany.motogo.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.motogo.domain.CompatibilidadProducto} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class CompatibilidadProductoDTO implements Serializable {

    private Long id;

    @NotNull
    private ProductoDTO producto;

    @NotNull
    private ModeloMotoDTO modeloMoto;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ProductoDTO getProducto() {
        return producto;
    }

    public void setProducto(ProductoDTO producto) {
        this.producto = producto;
    }

    public ModeloMotoDTO getModeloMoto() {
        return modeloMoto;
    }

    public void setModeloMoto(ModeloMotoDTO modeloMoto) {
        this.modeloMoto = modeloMoto;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CompatibilidadProductoDTO)) {
            return false;
        }

        CompatibilidadProductoDTO compatibilidadProductoDTO = (CompatibilidadProductoDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, compatibilidadProductoDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CompatibilidadProductoDTO{" +
            "id=" + getId() +
            ", producto=" + getProducto() +
            ", modeloMoto=" + getModeloMoto() +
            "}";
    }
}
