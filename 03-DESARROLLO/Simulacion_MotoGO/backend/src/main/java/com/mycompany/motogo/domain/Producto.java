package com.mycompany.motogo.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 * A Producto.
 */
@Entity
@Table(name = "producto")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Producto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 150)
    @Column(name = "nombre", length = 150, nullable = false)
    private String nombre;

    @NotNull
    @Size(max = 100)
    @Column(name = "referencia", length = 100, nullable = false)
    private String referencia;

    @NotNull
    @Size(max = 100)
    @Column(name = "marca", length = 100, nullable = false)
    private String marca;

    @Column(name = "descripcion")
    private String descripcion;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "producto")
    @JsonIgnoreProperties(value = { "producto", "modeloMoto" }, allowSetters = true)
    private Set<CompatibilidadProducto> compatibilidadProductoses = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "producto")
    @JsonIgnoreProperties(value = { "carritoDetalleses", "tienda", "producto" }, allowSetters = true)
    private Set<TiendaProducto> tiendaProductoses = new HashSet<>();

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "productoses", "categoriaProducto" }, allowSetters = true)
    private CategoriaEspecifica categoriaEspecifica;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Producto id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return this.nombre;
    }

    public Producto nombre(String nombre) {
        this.setNombre(nombre);
        return this;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getReferencia() {
        return this.referencia;
    }

    public Producto referencia(String referencia) {
        this.setReferencia(referencia);
        return this;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getMarca() {
        return this.marca;
    }

    public Producto marca(String marca) {
        this.setMarca(marca);
        return this;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getDescripcion() {
        return this.descripcion;
    }

    public Producto descripcion(String descripcion) {
        this.setDescripcion(descripcion);
        return this;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Set<CompatibilidadProducto> getCompatibilidadProductoses() {
        return this.compatibilidadProductoses;
    }

    public void setCompatibilidadProductoses(Set<CompatibilidadProducto> compatibilidadProductos) {
        if (this.compatibilidadProductoses != null) {
            this.compatibilidadProductoses.forEach(i -> i.setProducto(null));
        }
        if (compatibilidadProductos != null) {
            compatibilidadProductos.forEach(i -> i.setProducto(this));
        }
        this.compatibilidadProductoses = compatibilidadProductos;
    }

    public Producto compatibilidadProductoses(Set<CompatibilidadProducto> compatibilidadProductos) {
        this.setCompatibilidadProductoses(compatibilidadProductos);
        return this;
    }

    public Producto addCompatibilidadProductos(CompatibilidadProducto compatibilidadProducto) {
        this.compatibilidadProductoses.add(compatibilidadProducto);
        compatibilidadProducto.setProducto(this);
        return this;
    }

    public Producto removeCompatibilidadProductos(CompatibilidadProducto compatibilidadProducto) {
        this.compatibilidadProductoses.remove(compatibilidadProducto);
        compatibilidadProducto.setProducto(null);
        return this;
    }

    public Set<TiendaProducto> getTiendaProductoses() {
        return this.tiendaProductoses;
    }

    public void setTiendaProductoses(Set<TiendaProducto> tiendaProductos) {
        if (this.tiendaProductoses != null) {
            this.tiendaProductoses.forEach(i -> i.setProducto(null));
        }
        if (tiendaProductos != null) {
            tiendaProductos.forEach(i -> i.setProducto(this));
        }
        this.tiendaProductoses = tiendaProductos;
    }

    public Producto tiendaProductoses(Set<TiendaProducto> tiendaProductos) {
        this.setTiendaProductoses(tiendaProductos);
        return this;
    }

    public Producto addTiendaProductos(TiendaProducto tiendaProducto) {
        this.tiendaProductoses.add(tiendaProducto);
        tiendaProducto.setProducto(this);
        return this;
    }

    public Producto removeTiendaProductos(TiendaProducto tiendaProducto) {
        this.tiendaProductoses.remove(tiendaProducto);
        tiendaProducto.setProducto(null);
        return this;
    }

    public CategoriaEspecifica getCategoriaEspecifica() {
        return this.categoriaEspecifica;
    }

    public void setCategoriaEspecifica(CategoriaEspecifica categoriaEspecifica) {
        this.categoriaEspecifica = categoriaEspecifica;
    }

    public Producto categoriaEspecifica(CategoriaEspecifica categoriaEspecifica) {
        this.setCategoriaEspecifica(categoriaEspecifica);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Producto)) {
            return false;
        }
        return getId() != null && getId().equals(((Producto) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Producto{" +
            "id=" + getId() +
            ", nombre='" + getNombre() + "'" +
            ", referencia='" + getReferencia() + "'" +
            ", marca='" + getMarca() + "'" +
            ", descripcion='" + getDescripcion() + "'" +
            "}";
    }
}
