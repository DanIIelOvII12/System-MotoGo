package com.mycompany.motogo.service.dto;

import com.mycompany.motogo.domain.enumeration.Estado;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.motogo.domain.TiendaProducto} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TiendaProductoDTO implements Serializable {

    private Long id;

    @NotNull
    private BigDecimal precio;

    @NotNull
    private Integer stock;

    private Integer garantiaDias;

    @NotNull
    private Estado estado;

    private LocalDate fechaPublicacion;

    private LocalDate fechaActualizacion;

    @NotNull
    private TiendaDTO tienda;

    @NotNull
    private ProductoDTO producto;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Integer getGarantiaDias() {
        return garantiaDias;
    }

    public void setGarantiaDias(Integer garantiaDias) {
        this.garantiaDias = garantiaDias;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public LocalDate getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(LocalDate fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    public LocalDate getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(LocalDate fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public TiendaDTO getTienda() {
        return tienda;
    }

    public void setTienda(TiendaDTO tienda) {
        this.tienda = tienda;
    }

    public ProductoDTO getProducto() {
        return producto;
    }

    public void setProducto(ProductoDTO producto) {
        this.producto = producto;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TiendaProductoDTO)) {
            return false;
        }

        TiendaProductoDTO tiendaProductoDTO = (TiendaProductoDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, tiendaProductoDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TiendaProductoDTO{" +
            "id=" + getId() +
            ", precio=" + getPrecio() +
            ", stock=" + getStock() +
            ", garantiaDias=" + getGarantiaDias() +
            ", estado='" + getEstado() + "'" +
            ", fechaPublicacion='" + getFechaPublicacion() + "'" +
            ", fechaActualizacion='" + getFechaActualizacion() + "'" +
            ", tienda=" + getTienda() +
            ", producto=" + getProducto() +
            "}";
    }
}
