package com.mycompany.motogo.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 * A Departamento.
 */
@Entity
@Table(name = "departamento")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Departamento implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 50)
    @Column(name = "nombre_departamento", length = 50, nullable = false)
    private String nombreDepartamento;

    @Size(max = 50)
    @Column(name = "capital", length = 50)
    private String capital;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "departamento")
    @JsonIgnoreProperties(value = { "direccioneses", "departamento" }, allowSetters = true)
    private Set<Ciudad> ciudadeses = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Departamento id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreDepartamento() {
        return this.nombreDepartamento;
    }

    public Departamento nombreDepartamento(String nombreDepartamento) {
        this.setNombreDepartamento(nombreDepartamento);
        return this;
    }

    public void setNombreDepartamento(String nombreDepartamento) {
        this.nombreDepartamento = nombreDepartamento;
    }

    public String getCapital() {
        return this.capital;
    }

    public Departamento capital(String capital) {
        this.setCapital(capital);
        return this;
    }

    public void setCapital(String capital) {
        this.capital = capital;
    }

    public Set<Ciudad> getCiudadeses() {
        return this.ciudadeses;
    }

    public void setCiudadeses(Set<Ciudad> ciudads) {
        if (this.ciudadeses != null) {
            this.ciudadeses.forEach(i -> i.setDepartamento(null));
        }
        if (ciudads != null) {
            ciudads.forEach(i -> i.setDepartamento(this));
        }
        this.ciudadeses = ciudads;
    }

    public Departamento ciudadeses(Set<Ciudad> ciudads) {
        this.setCiudadeses(ciudads);
        return this;
    }

    public Departamento addCiudades(Ciudad ciudad) {
        this.ciudadeses.add(ciudad);
        ciudad.setDepartamento(this);
        return this;
    }

    public Departamento removeCiudades(Ciudad ciudad) {
        this.ciudadeses.remove(ciudad);
        ciudad.setDepartamento(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Departamento)) {
            return false;
        }
        return getId() != null && getId().equals(((Departamento) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Departamento{" +
            "id=" + getId() +
            ", nombreDepartamento='" + getNombreDepartamento() + "'" +
            ", capital='" + getCapital() + "'" +
            "}";
    }
}
