package com.mycompany.motogo.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 * A TipoVehiculo.
 */
@Entity
@Table(name = "tipo_vehiculo")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TipoVehiculo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 50)
    @Column(name = "nom_vehiculo", length = 50, nullable = false)
    private String nomVehiculo;

    @NotNull
    @Column(name = "activo", nullable = false)
    private Boolean activo;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "tipoVehiculo")
    @JsonIgnoreProperties(value = { "repartidor", "tipoVehiculo" }, allowSetters = true)
    private Set<Vehiculo> vehiculoses = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public TipoVehiculo id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomVehiculo() {
        return this.nomVehiculo;
    }

    public TipoVehiculo nomVehiculo(String nomVehiculo) {
        this.setNomVehiculo(nomVehiculo);
        return this;
    }

    public void setNomVehiculo(String nomVehiculo) {
        this.nomVehiculo = nomVehiculo;
    }

    public Boolean getActivo() {
        return this.activo;
    }

    public TipoVehiculo activo(Boolean activo) {
        this.setActivo(activo);
        return this;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public Set<Vehiculo> getVehiculoses() {
        return this.vehiculoses;
    }

    public void setVehiculoses(Set<Vehiculo> vehiculos) {
        if (this.vehiculoses != null) {
            this.vehiculoses.forEach(i -> i.setTipoVehiculo(null));
        }
        if (vehiculos != null) {
            vehiculos.forEach(i -> i.setTipoVehiculo(this));
        }
        this.vehiculoses = vehiculos;
    }

    public TipoVehiculo vehiculoses(Set<Vehiculo> vehiculos) {
        this.setVehiculoses(vehiculos);
        return this;
    }

    public TipoVehiculo addVehiculos(Vehiculo vehiculo) {
        this.vehiculoses.add(vehiculo);
        vehiculo.setTipoVehiculo(this);
        return this;
    }

    public TipoVehiculo removeVehiculos(Vehiculo vehiculo) {
        this.vehiculoses.remove(vehiculo);
        vehiculo.setTipoVehiculo(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TipoVehiculo)) {
            return false;
        }
        return getId() != null && getId().equals(((TipoVehiculo) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TipoVehiculo{" +
            "id=" + getId() +
            ", nomVehiculo='" + getNomVehiculo() + "'" +
            ", activo='" + getActivo() + "'" +
            "}";
    }
}
