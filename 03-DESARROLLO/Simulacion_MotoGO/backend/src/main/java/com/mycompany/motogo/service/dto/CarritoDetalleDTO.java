package com.mycompany.motogo.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.motogo.domain.CarritoDetalle} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class CarritoDetalleDTO implements Serializable {

    private Long id;

    @NotNull
    private Integer cantidad;

    @NotNull
    private BigDecimal precioUnitario;

    @NotNull
    private BigDecimal subtotal;

    private LocalDate fechaAgregado;

    @NotNull
    private TiendaProductoDTO tiendaProducto;

    @NotNull
    private CarritoDTO carrito;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public LocalDate getFechaAgregado() {
        return fechaAgregado;
    }

    public void setFechaAgregado(LocalDate fechaAgregado) {
        this.fechaAgregado = fechaAgregado;
    }

    public TiendaProductoDTO getTiendaProducto() {
        return tiendaProducto;
    }

    public void setTiendaProducto(TiendaProductoDTO tiendaProducto) {
        this.tiendaProducto = tiendaProducto;
    }

    public CarritoDTO getCarrito() {
        return carrito;
    }

    public void setCarrito(CarritoDTO carrito) {
        this.carrito = carrito;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CarritoDetalleDTO)) {
            return false;
        }

        CarritoDetalleDTO carritoDetalleDTO = (CarritoDetalleDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, carritoDetalleDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CarritoDetalleDTO{" +
            "id=" + getId() +
            ", cantidad=" + getCantidad() +
            ", precioUnitario=" + getPrecioUnitario() +
            ", subtotal=" + getSubtotal() +
            ", fechaAgregado='" + getFechaAgregado() + "'" +
            ", tiendaProducto=" + getTiendaProducto() +
            ", carrito=" + getCarrito() +
            "}";
    }
}
