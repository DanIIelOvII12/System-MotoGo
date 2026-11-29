package com.mycompany.motogo.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 * A Ciudad.
 */
@Entity
@Table(name = "ciudad")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Ciudad implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 100)
    @Column(name = "nombre_ciudad", length = 100, nullable = false)
    private String nombreCiudad;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "ciudad")
    @JsonIgnoreProperties(value = { "pedidoses", "cliente", "ciudad" }, allowSetters = true)
    private Set<Direccion> direccioneses = new HashSet<>();

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "ciudadeses" }, allowSetters = true)
    private Departamento departamento;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Ciudad id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreCiudad() {
        return this.nombreCiudad;
    }

    public Ciudad nombreCiudad(String nombreCiudad) {
        this.setNombreCiudad(nombreCiudad);
        return this;
    }

    public void setNombreCiudad(String nombreCiudad) {
        this.nombreCiudad = nombreCiudad;
    }

    public Set<Direccion> getDireccioneses() {
        return this.direccioneses;
    }

    public void setDireccioneses(Set<Direccion> direccions) {
        if (this.direccioneses != null) {
            this.direccioneses.forEach(i -> i.setCiudad(null));
        }
        if (direccions != null) {
            direccions.forEach(i -> i.setCiudad(this));
        }
        this.direccioneses = direccions;
    }

    public Ciudad direccioneses(Set<Direccion> direccions) {
        this.setDireccioneses(direccions);
        return this;
    }

    public Ciudad addDirecciones(Direccion direccion) {
        this.direccioneses.add(direccion);
        direccion.setCiudad(this);
        return this;
    }

    public Ciudad removeDirecciones(Direccion direccion) {
        this.direccioneses.remove(direccion);
        direccion.setCiudad(null);
        return this;
    }

    public Departamento getDepartamento() {
        return this.departamento;
    }

    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }

    public Ciudad departamento(Departamento departamento) {
        this.setDepartamento(departamento);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Ciudad)) {
            return false;
        }
        return getId() != null && getId().equals(((Ciudad) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Ciudad{" +
            "id=" + getId() +
            ", nombreCiudad='" + getNombreCiudad() + "'" +
            "}";
    }
}
