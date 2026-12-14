package com.mycompany.motogo.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.motogo.domain.Carrito} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class CarritoDTO implements Serializable {

    private Long id;

    private LocalDate fechaActualizacion;

    @NotNull
    private ClienteDTO cliente;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(LocalDate fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public ClienteDTO getCliente() {
        return cliente;
    }

    public void setCliente(ClienteDTO cliente) {
        this.cliente = cliente;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CarritoDTO)) {
            return false;
        }

        CarritoDTO carritoDTO = (CarritoDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, carritoDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CarritoDTO{" +
            "id=" + getId() +
            ", fechaActualizacion='" + getFechaActualizacion() + "'" +
            ", cliente=" + getCliente() +
            "}";
    }
}
