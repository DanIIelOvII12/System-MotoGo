package com.mycompany.motogo.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;

/**
 * A CompatibilidadProducto.
 */
@Entity
@Table(name = "compatibilidad_producto")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class CompatibilidadProducto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "compatibilidadProductoses", "tiendaProductoses", "categoriaEspecifica" }, allowSetters = true)
    private Producto producto;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "compatibilidadProductoses", "marcaMoto" }, allowSetters = true)
    private ModeloMoto modeloMoto;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public CompatibilidadProducto id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Producto getProducto() {
        return this.producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public CompatibilidadProducto producto(Producto producto) {
        this.setProducto(producto);
        return this;
    }

    public ModeloMoto getModeloMoto() {
        return this.modeloMoto;
    }

    public void setModeloMoto(ModeloMoto modeloMoto) {
        this.modeloMoto = modeloMoto;
    }

    public CompatibilidadProducto modeloMoto(ModeloMoto modeloMoto) {
        this.setModeloMoto(modeloMoto);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CompatibilidadProducto)) {
            return false;
        }
        return getId() != null && getId().equals(((CompatibilidadProducto) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CompatibilidadProducto{" +
            "id=" + getId() +
            "}";
    }
}
