package com.mycompany.motogo.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mycompany.motogo.domain.enumeration.Estado;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

/**
 * A TiendaProducto.
 */
@Entity
@Table(name = "tienda_producto")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TiendaProducto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "precio", precision = 21, scale = 2, nullable = false)
    private BigDecimal precio;

    @NotNull
    @Column(name = "stock", nullable = false)
    private Integer stock;

    @Column(name = "garantia_dias")
    private Integer garantiaDias;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private Estado estado;

    @Column(name = "fecha_publicacion")
    private LocalDate fechaPublicacion;

    @Column(name = "fecha_actualizacion")
    private LocalDate fechaActualizacion;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "tiendaProducto")
    @JsonIgnoreProperties(value = { "pedidoses", "tiendaProducto", "carrito" }, allowSetters = true)
    private Set<CarritoDetalle> carritoDetalleses = new HashSet<>();

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "tiendaProductoses", "tiendaCategoriases", "cliente" }, allowSetters = true)
    private Tienda tienda;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "compatibilidadProductoses", "tiendaProductoses", "categoriaEspecifica" }, allowSetters = true)
    private Producto producto;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public TiendaProducto id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getPrecio() {
        return this.precio;
    }

    public TiendaProducto precio(BigDecimal precio) {
        this.setPrecio(precio);
        return this;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public Integer getStock() {
        return this.stock;
    }

    public TiendaProducto stock(Integer stock) {
        this.setStock(stock);
        return this;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Integer getGarantiaDias() {
        return this.garantiaDias;
    }

    public TiendaProducto garantiaDias(Integer garantiaDias) {
        this.setGarantiaDias(garantiaDias);
        return this;
    }

    public void setGarantiaDias(Integer garantiaDias) {
        this.garantiaDias = garantiaDias;
    }

    public Estado getEstado() {
        return this.estado;
    }

    public TiendaProducto estado(Estado estado) {
        this.setEstado(estado);
        return this;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public LocalDate getFechaPublicacion() {
        return this.fechaPublicacion;
    }

    public TiendaProducto fechaPublicacion(LocalDate fechaPublicacion) {
        this.setFechaPublicacion(fechaPublicacion);
        return this;
    }

    public void setFechaPublicacion(LocalDate fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    public LocalDate getFechaActualizacion() {
        return this.fechaActualizacion;
    }

    public TiendaProducto fechaActualizacion(LocalDate fechaActualizacion) {
        this.setFechaActualizacion(fechaActualizacion);
        return this;
    }

    public void setFechaActualizacion(LocalDate fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public Set<CarritoDetalle> getCarritoDetalleses() {
        return this.carritoDetalleses;
    }

    public void setCarritoDetalleses(Set<CarritoDetalle> carritoDetalles) {
        if (this.carritoDetalleses != null) {
            this.carritoDetalleses.forEach(i -> i.setTiendaProducto(null));
        }
        if (carritoDetalles != null) {
            carritoDetalles.forEach(i -> i.setTiendaProducto(this));
        }
        this.carritoDetalleses = carritoDetalles;
    }

    public TiendaProducto carritoDetalleses(Set<CarritoDetalle> carritoDetalles) {
        this.setCarritoDetalleses(carritoDetalles);
        return this;
    }

    public TiendaProducto addCarritoDetalles(CarritoDetalle carritoDetalle) {
        this.carritoDetalleses.add(carritoDetalle);
        carritoDetalle.setTiendaProducto(this);
        return this;
    }

    public TiendaProducto removeCarritoDetalles(CarritoDetalle carritoDetalle) {
        this.carritoDetalleses.remove(carritoDetalle);
        carritoDetalle.setTiendaProducto(null);
        return this;
    }

    public Tienda getTienda() {
        return this.tienda;
    }

    public void setTienda(Tienda tienda) {
        this.tienda = tienda;
    }

    public TiendaProducto tienda(Tienda tienda) {
        this.setTienda(tienda);
        return this;
    }

    public Producto getProducto() {
        return this.producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public TiendaProducto producto(Producto producto) {
        this.setProducto(producto);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TiendaProducto)) {
            return false;
        }
        return getId() != null && getId().equals(((TiendaProducto) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TiendaProducto{" +
            "id=" + getId() +
            ", precio=" + getPrecio() +
            ", stock=" + getStock() +
            ", garantiaDias=" + getGarantiaDias() +
            ", estado='" + getEstado() + "'" +
            ", fechaPublicacion='" + getFechaPublicacion() + "'" +
            ", fechaActualizacion='" + getFechaActualizacion() + "'" +
            "}";
    }
}
