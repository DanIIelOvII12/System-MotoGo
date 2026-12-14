package com.mycompany.motogo.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

/**
 * A CarritoDetalle.
 */
@Entity
@Table(name = "carrito_detalle")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class CarritoDetalle implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "cantidad", nullable = false)
    private Integer cantidad;

    @NotNull
    @Column(name = "precio_unitario", precision = 21, scale = 2, nullable = false)
    private BigDecimal precioUnitario;

    @NotNull
    @Column(name = "subtotal", precision = 21, scale = 2, nullable = false)
    private BigDecimal subtotal;

    @Column(name = "fecha_agregado")
    private LocalDate fechaAgregado;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "carritoDetalle")
    @JsonIgnoreProperties(value = { "factura", "pago", "cliente", "direccion", "carritoDetalle" }, allowSetters = true)
    private Set<Pedido> pedidoses = new HashSet<>();

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "carritoDetalleses", "tienda", "producto" }, allowSetters = true)
    private TiendaProducto tiendaProducto;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "cliente", "carritoDetalleses" }, allowSetters = true)
    private Carrito carrito;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public CarritoDetalle id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getCantidad() {
        return this.cantidad;
    }

    public CarritoDetalle cantidad(Integer cantidad) {
        this.setCantidad(cantidad);
        return this;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecioUnitario() {
        return this.precioUnitario;
    }

    public CarritoDetalle precioUnitario(BigDecimal precioUnitario) {
        this.setPrecioUnitario(precioUnitario);
        return this;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public BigDecimal getSubtotal() {
        return this.subtotal;
    }

    public CarritoDetalle subtotal(BigDecimal subtotal) {
        this.setSubtotal(subtotal);
        return this;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public LocalDate getFechaAgregado() {
        return this.fechaAgregado;
    }

    public CarritoDetalle fechaAgregado(LocalDate fechaAgregado) {
        this.setFechaAgregado(fechaAgregado);
        return this;
    }

    public void setFechaAgregado(LocalDate fechaAgregado) {
        this.fechaAgregado = fechaAgregado;
    }

    public Set<Pedido> getPedidoses() {
        return this.pedidoses;
    }

    public void setPedidoses(Set<Pedido> pedidos) {
        if (this.pedidoses != null) {
            this.pedidoses.forEach(i -> i.setCarritoDetalle(null));
        }
        if (pedidos != null) {
            pedidos.forEach(i -> i.setCarritoDetalle(this));
        }
        this.pedidoses = pedidos;
    }

    public CarritoDetalle pedidoses(Set<Pedido> pedidos) {
        this.setPedidoses(pedidos);
        return this;
    }

    public CarritoDetalle addPedidos(Pedido pedido) {
        this.pedidoses.add(pedido);
        pedido.setCarritoDetalle(this);
        return this;
    }

    public CarritoDetalle removePedidos(Pedido pedido) {
        this.pedidoses.remove(pedido);
        pedido.setCarritoDetalle(null);
        return this;
    }

    public TiendaProducto getTiendaProducto() {
        return this.tiendaProducto;
    }

    public void setTiendaProducto(TiendaProducto tiendaProducto) {
        this.tiendaProducto = tiendaProducto;
    }

    public CarritoDetalle tiendaProducto(TiendaProducto tiendaProducto) {
        this.setTiendaProducto(tiendaProducto);
        return this;
    }

    public Carrito getCarrito() {
        return this.carrito;
    }

    public void setCarrito(Carrito carrito) {
        this.carrito = carrito;
    }

    public CarritoDetalle carrito(Carrito carrito) {
        this.setCarrito(carrito);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CarritoDetalle)) {
            return false;
        }
        return getId() != null && getId().equals(((CarritoDetalle) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CarritoDetalle{" +
            "id=" + getId() +
            ", cantidad=" + getCantidad() +
            ", precioUnitario=" + getPrecioUnitario() +
            ", subtotal=" + getSubtotal() +
            ", fechaAgregado='" + getFechaAgregado() + "'" +
            "}";
    }
}
