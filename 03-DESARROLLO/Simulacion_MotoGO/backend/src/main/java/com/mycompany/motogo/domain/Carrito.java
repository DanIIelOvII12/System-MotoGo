package com.mycompany.motogo.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

/**
 * A Carrito.
 */
@Entity
@Table(name = "carrito")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Carrito implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @Column(name = "fecha_actualizacion")
    private LocalDate fechaActualizacion;

    @JsonIgnoreProperties(
        value = { "user", "direccioneses", "tiendases", "pedidoses", "repartidor", "carrito", "tipoDocumento" },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @NotNull
    @JoinColumn(unique = true)
    private Cliente cliente;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "carrito")
    @JsonIgnoreProperties(value = { "pedidoses", "tiendaProducto", "carrito" }, allowSetters = true)
    private Set<CarritoDetalle> carritoDetalleses = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Carrito id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getFechaActualizacion() {
        return this.fechaActualizacion;
    }

    public Carrito fechaActualizacion(LocalDate fechaActualizacion) {
        this.setFechaActualizacion(fechaActualizacion);
        return this;
    }

    public void setFechaActualizacion(LocalDate fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public Cliente getCliente() {
        return this.cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Carrito cliente(Cliente cliente) {
        this.setCliente(cliente);
        return this;
    }

    public Set<CarritoDetalle> getCarritoDetalleses() {
        return this.carritoDetalleses;
    }

    public void setCarritoDetalleses(Set<CarritoDetalle> carritoDetalles) {
        if (this.carritoDetalleses != null) {
            this.carritoDetalleses.forEach(i -> i.setCarrito(null));
        }
        if (carritoDetalles != null) {
            carritoDetalles.forEach(i -> i.setCarrito(this));
        }
        this.carritoDetalleses = carritoDetalles;
    }

    public Carrito carritoDetalleses(Set<CarritoDetalle> carritoDetalles) {
        this.setCarritoDetalleses(carritoDetalles);
        return this;
    }

    public Carrito addCarritoDetalles(CarritoDetalle carritoDetalle) {
        this.carritoDetalleses.add(carritoDetalle);
        carritoDetalle.setCarrito(this);
        return this;
    }

    public Carrito removeCarritoDetalles(CarritoDetalle carritoDetalle) {
        this.carritoDetalleses.remove(carritoDetalle);
        carritoDetalle.setCarrito(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Carrito)) {
            return false;
        }
        return getId() != null && getId().equals(((Carrito) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Carrito{" +
            "id=" + getId() +
            ", fechaActualizacion='" + getFechaActualizacion() + "'" +
            "}";
    }
}
