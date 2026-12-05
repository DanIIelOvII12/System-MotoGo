package com.mycompany.motogo.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 * A MetodoPago.
 */
@Entity
@Table(name = "metodo_pago")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MetodoPago implements Serializable {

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

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "metodoPago")
    @JsonIgnoreProperties(value = { "pedido", "metodoPago" }, allowSetters = true)
    private Set<Pago> pagoses = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public MetodoPago id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return this.nombre;
    }

    public MetodoPago nombre(String nombre) {
        this.setNombre(nombre);
        return this;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Set<Pago> getPagoses() {
        return this.pagoses;
    }

    public void setPagoses(Set<Pago> pagos) {
        if (this.pagoses != null) {
            this.pagoses.forEach(i -> i.setMetodoPago(null));
        }
        if (pagos != null) {
            pagos.forEach(i -> i.setMetodoPago(this));
        }
        this.pagoses = pagos;
    }

    public MetodoPago pagoses(Set<Pago> pagos) {
        this.setPagoses(pagos);
        return this;
    }

    public MetodoPago addPagos(Pago pago) {
        this.pagoses.add(pago);
        pago.setMetodoPago(this);
        return this;
    }

    public MetodoPago removePagos(Pago pago) {
        this.pagoses.remove(pago);
        pago.setMetodoPago(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MetodoPago)) {
            return false;
        }
        return getId() != null && getId().equals(((MetodoPago) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MetodoPago{" +
            "id=" + getId() +
            ", nombre='" + getNombre() + "'" +
            "}";
    }
}
