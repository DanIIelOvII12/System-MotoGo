package com.mycompany.motogo.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 * A CategoriaEspecifica.
 */
@Entity
@Table(name = "categoria_especifica")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class CategoriaEspecifica implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 100)
    @Column(name = "nombre", length = 100, nullable = false)
    private String nombre;

    @Size(max = 255)
    @Column(name = "descripcion", length = 255)
    private String descripcion;

    @NotNull
    @Column(name = "activo", nullable = false)
    private Boolean activo;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "categoriaEspecifica")
    @JsonIgnoreProperties(value = { "compatibilidadProductoses", "tiendaProductoses", "categoriaEspecifica" }, allowSetters = true)
    private Set<Producto> productoses = new HashSet<>();

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "tiendaCategoriases", "categoriaEspecificases" }, allowSetters = true)
    private CategoriaProducto categoriaProducto;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public CategoriaEspecifica id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return this.nombre;
    }

    public CategoriaEspecifica nombre(String nombre) {
        this.setNombre(nombre);
        return this;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return this.descripcion;
    }

    public CategoriaEspecifica descripcion(String descripcion) {
        this.setDescripcion(descripcion);
        return this;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Boolean getActivo() {
        return this.activo;
    }

    public CategoriaEspecifica activo(Boolean activo) {
        this.setActivo(activo);
        return this;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public Set<Producto> getProductoses() {
        return this.productoses;
    }

    public void setProductoses(Set<Producto> productos) {
        if (this.productoses != null) {
            this.productoses.forEach(i -> i.setCategoriaEspecifica(null));
        }
        if (productos != null) {
            productos.forEach(i -> i.setCategoriaEspecifica(this));
        }
        this.productoses = productos;
    }

    public CategoriaEspecifica productoses(Set<Producto> productos) {
        this.setProductoses(productos);
        return this;
    }

    public CategoriaEspecifica addProductos(Producto producto) {
        this.productoses.add(producto);
        producto.setCategoriaEspecifica(this);
        return this;
    }

    public CategoriaEspecifica removeProductos(Producto producto) {
        this.productoses.remove(producto);
        producto.setCategoriaEspecifica(null);
        return this;
    }

    public CategoriaProducto getCategoriaProducto() {
        return this.categoriaProducto;
    }

    public void setCategoriaProducto(CategoriaProducto categoriaProducto) {
        this.categoriaProducto = categoriaProducto;
    }

    public CategoriaEspecifica categoriaProducto(CategoriaProducto categoriaProducto) {
        this.setCategoriaProducto(categoriaProducto);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CategoriaEspecifica)) {
            return false;
        }
        return getId() != null && getId().equals(((CategoriaEspecifica) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CategoriaEspecifica{" +
            "id=" + getId() +
            ", nombre='" + getNombre() + "'" +
            ", descripcion='" + getDescripcion() + "'" +
            ", activo='" + getActivo() + "'" +
            "}";
    }
}
