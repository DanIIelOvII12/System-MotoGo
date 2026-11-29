package com.mycompany.motogo.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.motogo.domain.TiendaCategoria} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TiendaCategoriaDTO implements Serializable {

    private Long id;

    @NotNull
    private TiendaDTO tienda;

    @NotNull
    private CategoriaProductoDTO categoriaProducto;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TiendaDTO getTienda() {
        return tienda;
    }

    public void setTienda(TiendaDTO tienda) {
        this.tienda = tienda;
    }

    public CategoriaProductoDTO getCategoriaProducto() {
        return categoriaProducto;
    }

    public void setCategoriaProducto(CategoriaProductoDTO categoriaProducto) {
        this.categoriaProducto = categoriaProducto;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TiendaCategoriaDTO)) {
            return false;
        }

        TiendaCategoriaDTO tiendaCategoriaDTO = (TiendaCategoriaDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, tiendaCategoriaDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TiendaCategoriaDTO{" +
            "id=" + getId() +
            ", tienda=" + getTienda() +
            ", categoriaProducto=" + getCategoriaProducto() +
            "}";
    }
}
