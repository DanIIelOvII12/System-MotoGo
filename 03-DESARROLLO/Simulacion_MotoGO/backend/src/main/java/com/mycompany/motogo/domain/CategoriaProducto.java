package com.mycompany.motogo.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mycompany.motogo.domain.enumeration.Estado;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

/**
 * A CategoriaProducto.
 */
@Entity
@Table(name = "categoria_producto")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class CategoriaProducto implements Serializable {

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
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private Estado estado;

    @Column(name = "fecha_creacion")
    private LocalDate fechaCreacion;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "categoriaProducto")
    @JsonIgnoreProperties(value = { "tienda", "categoriaProducto" }, allowSetters = true)
    private Set<TiendaCategoria> tiendaCategoriases = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "categoriaProducto")
    @JsonIgnoreProperties(value = { "productoses", "categoriaProducto" }, allowSetters = true)
    private Set<CategoriaEspecifica> categoriaEspecificases = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public CategoriaProducto id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return this.nombre;
    }

    public CategoriaProducto nombre(String nombre) {
        this.setNombre(nombre);
        return this;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return this.descripcion;
    }

    public CategoriaProducto descripcion(String descripcion) {
        this.setDescripcion(descripcion);
        return this;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Estado getEstado() {
        return this.estado;
    }

    public CategoriaProducto estado(Estado estado) {
        this.setEstado(estado);
        return this;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public LocalDate getFechaCreacion() {
        return this.fechaCreacion;
    }

    public CategoriaProducto fechaCreacion(LocalDate fechaCreacion) {
        this.setFechaCreacion(fechaCreacion);
        return this;
    }

    public void setFechaCreacion(LocalDate fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public Set<TiendaCategoria> getTiendaCategoriases() {
        return this.tiendaCategoriases;
    }

    public void setTiendaCategoriases(Set<TiendaCategoria> tiendaCategorias) {
        if (this.tiendaCategoriases != null) {
            this.tiendaCategoriases.forEach(i -> i.setCategoriaProducto(null));
        }
        if (tiendaCategorias != null) {
            tiendaCategorias.forEach(i -> i.setCategoriaProducto(this));
        }
        this.tiendaCategoriases = tiendaCategorias;
    }

    public CategoriaProducto tiendaCategoriases(Set<TiendaCategoria> tiendaCategorias) {
        this.setTiendaCategoriases(tiendaCategorias);
        return this;
    }

    public CategoriaProducto addTiendaCategorias(TiendaCategoria tiendaCategoria) {
        this.tiendaCategoriases.add(tiendaCategoria);
        tiendaCategoria.setCategoriaProducto(this);
        return this;
    }

    public CategoriaProducto removeTiendaCategorias(TiendaCategoria tiendaCategoria) {
        this.tiendaCategoriases.remove(tiendaCategoria);
        tiendaCategoria.setCategoriaProducto(null);
        return this;
    }

    public Set<CategoriaEspecifica> getCategoriaEspecificases() {
        return this.categoriaEspecificases;
    }

    public void setCategoriaEspecificases(Set<CategoriaEspecifica> categoriaEspecificas) {
        if (this.categoriaEspecificases != null) {
            this.categoriaEspecificases.forEach(i -> i.setCategoriaProducto(null));
        }
        if (categoriaEspecificas != null) {
            categoriaEspecificas.forEach(i -> i.setCategoriaProducto(this));
        }
        this.categoriaEspecificases = categoriaEspecificas;
    }

    public CategoriaProducto categoriaEspecificases(Set<CategoriaEspecifica> categoriaEspecificas) {
        this.setCategoriaEspecificases(categoriaEspecificas);
        return this;
    }

    public CategoriaProducto addCategoriaEspecificas(CategoriaEspecifica categoriaEspecifica) {
        this.categoriaEspecificases.add(categoriaEspecifica);
        categoriaEspecifica.setCategoriaProducto(this);
        return this;
    }

    public CategoriaProducto removeCategoriaEspecificas(CategoriaEspecifica categoriaEspecifica) {
        this.categoriaEspecificases.remove(categoriaEspecifica);
        categoriaEspecifica.setCategoriaProducto(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CategoriaProducto)) {
            return false;
        }
        return getId() != null && getId().equals(((CategoriaProducto) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CategoriaProducto{" +
            "id=" + getId() +
            ", nombre='" + getNombre() + "'" +
            ", descripcion='" + getDescripcion() + "'" +
            ", estado='" + getEstado() + "'" +
            ", fechaCreacion='" + getFechaCreacion() + "'" +
            "}";
    }
}
