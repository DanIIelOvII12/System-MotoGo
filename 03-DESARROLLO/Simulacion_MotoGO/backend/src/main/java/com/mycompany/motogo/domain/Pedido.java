package com.mycompany.motogo.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mycompany.motogo.domain.enumeration.Estado;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * A Pedido.
 */
@Entity
@Table(name = "pedido")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Pedido implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "fecha_registro", nullable = false)
    private LocalDate fechaRegistro;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private Estado estado;

    @JsonIgnoreProperties(value = { "pedido" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "pedido")
    private Factura factura;

    @JsonIgnoreProperties(value = { "pedido", "metodoPago" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "pedido")
    private Pago pago;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(
        value = { "user", "direccioneses", "tiendases", "pedidoses", "repartidor", "carrito", "tipoDocumento" },
        allowSetters = true
    )
    private Cliente cliente;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "pedidoses", "cliente", "ciudad" }, allowSetters = true)
    private Direccion direccion;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "pedidoses", "tiendaProducto", "carrito" }, allowSetters = true)
    private CarritoDetalle carritoDetalle;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Pedido id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getFechaRegistro() {
        return this.fechaRegistro;
    }

    public Pedido fechaRegistro(LocalDate fechaRegistro) {
        this.setFechaRegistro(fechaRegistro);
        return this;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Estado getEstado() {
        return this.estado;
    }

    public Pedido estado(Estado estado) {
        this.setEstado(estado);
        return this;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public Factura getFactura() {
        return this.factura;
    }

    public void setFactura(Factura factura) {
        if (this.factura != null) {
            this.factura.setPedido(null);
        }
        if (factura != null) {
            factura.setPedido(this);
        }
        this.factura = factura;
    }

    public Pedido factura(Factura factura) {
        this.setFactura(factura);
        return this;
    }

    public Pago getPago() {
        return this.pago;
    }

    public void setPago(Pago pago) {
        if (this.pago != null) {
            this.pago.setPedido(null);
        }
        if (pago != null) {
            pago.setPedido(this);
        }
        this.pago = pago;
    }

    public Pedido pago(Pago pago) {
        this.setPago(pago);
        return this;
    }

    public Cliente getCliente() {
        return this.cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Pedido cliente(Cliente cliente) {
        this.setCliente(cliente);
        return this;
    }

    public Direccion getDireccion() {
        return this.direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    public Pedido direccion(Direccion direccion) {
        this.setDireccion(direccion);
        return this;
    }

    public CarritoDetalle getCarritoDetalle() {
        return this.carritoDetalle;
    }

    public void setCarritoDetalle(CarritoDetalle carritoDetalle) {
        this.carritoDetalle = carritoDetalle;
    }

    public Pedido carritoDetalle(CarritoDetalle carritoDetalle) {
        this.setCarritoDetalle(carritoDetalle);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Pedido)) {
            return false;
        }
        return getId() != null && getId().equals(((Pedido) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Pedido{" +
            "id=" + getId() +
            ", fechaRegistro='" + getFechaRegistro() + "'" +
            ", estado='" + getEstado() + "'" +
            "}";
    }
}
