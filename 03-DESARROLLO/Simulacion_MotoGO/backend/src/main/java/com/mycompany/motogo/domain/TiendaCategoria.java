package com.mycompany.motogo.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;

/**
 * A TiendaCategoria.
 */
@Entity
@Table(name = "tienda_categoria")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TiendaCategoria implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "tiendaProductoses", "tiendaCategoriases", "cliente" }, allowSetters = true)
    private Tienda tienda;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "tiendaCategoriases", "categoriaEspecificases" }, allowSetters = true)
    private CategoriaProducto categoriaProducto;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public TiendaCategoria id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Tienda getTienda() {
        return this.tienda;
    }

    public void setTienda(Tienda tienda) {
        this.tienda = tienda;
    }

    public TiendaCategoria tienda(Tienda tienda) {
        this.setTienda(tienda);
        return this;
    }

    public CategoriaProducto getCategoriaProducto() {
        return this.categoriaProducto;
    }

    public void setCategoriaProducto(CategoriaProducto categoriaProducto) {
        this.categoriaProducto = categoriaProducto;
    }

    public TiendaCategoria categoriaProducto(CategoriaProducto categoriaProducto) {
        this.setCategoriaProducto(categoriaProducto);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TiendaCategoria)) {
            return false;
        }
        return getId() != null && getId().equals(((TiendaCategoria) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TiendaCategoria{" +
            "id=" + getId() +
            "}";
    }
}
