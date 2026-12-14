package com.mycompany.motogo.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 * A MarcaMoto.
 */
@Entity
@Table(name = "marca_moto")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MarcaMoto implements Serializable {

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

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "marcaMoto")
    @JsonIgnoreProperties(value = { "compatibilidadProductoses", "marcaMoto" }, allowSetters = true)
    private Set<ModeloMoto> modeloMotoses = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public MarcaMoto id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return this.nombre;
    }

    public MarcaMoto nombre(String nombre) {
        this.setNombre(nombre);
        return this;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Set<ModeloMoto> getModeloMotoses() {
        return this.modeloMotoses;
    }

    public void setModeloMotoses(Set<ModeloMoto> modeloMotos) {
        if (this.modeloMotoses != null) {
            this.modeloMotoses.forEach(i -> i.setMarcaMoto(null));
        }
        if (modeloMotos != null) {
            modeloMotos.forEach(i -> i.setMarcaMoto(this));
        }
        this.modeloMotoses = modeloMotos;
    }

    public MarcaMoto modeloMotoses(Set<ModeloMoto> modeloMotos) {
        this.setModeloMotoses(modeloMotos);
        return this;
    }

    public MarcaMoto addModeloMotos(ModeloMoto modeloMoto) {
        this.modeloMotoses.add(modeloMoto);
        modeloMoto.setMarcaMoto(this);
        return this;
    }

    public MarcaMoto removeModeloMotos(ModeloMoto modeloMoto) {
        this.modeloMotoses.remove(modeloMoto);
        modeloMoto.setMarcaMoto(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MarcaMoto)) {
            return false;
        }
        return getId() != null && getId().equals(((MarcaMoto) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MarcaMoto{" +
            "id=" + getId() +
            ", nombre='" + getNombre() + "'" +
            "}";
    }
}
