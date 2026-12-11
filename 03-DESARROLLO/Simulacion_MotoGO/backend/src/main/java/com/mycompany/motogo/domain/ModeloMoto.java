package com.mycompany.motogo.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 * A ModeloMoto.
 */
@Entity
@Table(name = "modelo_moto")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ModeloMoto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 100)
    @Column(name = "nombre_modelo", length = 100, nullable = false)
    private String nombreModelo;

    @NotNull
    @Column(name = "cilindraje", nullable = false)
    private Integer cilindraje;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "modeloMoto")
    @JsonIgnoreProperties(value = { "producto", "modeloMoto" }, allowSetters = true)
    private Set<CompatibilidadProducto> compatibilidadProductoses = new HashSet<>();

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "modeloMotoses" }, allowSetters = true)
    private MarcaMoto marcaMoto;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ModeloMoto id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreModelo() {
        return this.nombreModelo;
    }

    public ModeloMoto nombreModelo(String nombreModelo) {
        this.setNombreModelo(nombreModelo);
        return this;
    }

    public void setNombreModelo(String nombreModelo) {
        this.nombreModelo = nombreModelo;
    }

    public Integer getCilindraje() {
        return this.cilindraje;
    }

    public ModeloMoto cilindraje(Integer cilindraje) {
        this.setCilindraje(cilindraje);
        return this;
    }

    public void setCilindraje(Integer cilindraje) {
        this.cilindraje = cilindraje;
    }

    public Set<CompatibilidadProducto> getCompatibilidadProductoses() {
        return this.compatibilidadProductoses;
    }

    public void setCompatibilidadProductoses(Set<CompatibilidadProducto> compatibilidadProductos) {
        if (this.compatibilidadProductoses != null) {
            this.compatibilidadProductoses.forEach(i -> i.setModeloMoto(null));
        }
        if (compatibilidadProductos != null) {
            compatibilidadProductos.forEach(i -> i.setModeloMoto(this));
        }
        this.compatibilidadProductoses = compatibilidadProductos;
    }

    public ModeloMoto compatibilidadProductoses(Set<CompatibilidadProducto> compatibilidadProductos) {
        this.setCompatibilidadProductoses(compatibilidadProductos);
        return this;
    }

    public ModeloMoto addCompatibilidadProductos(CompatibilidadProducto compatibilidadProducto) {
        this.compatibilidadProductoses.add(compatibilidadProducto);
        compatibilidadProducto.setModeloMoto(this);
        return this;
    }

    public ModeloMoto removeCompatibilidadProductos(CompatibilidadProducto compatibilidadProducto) {
        this.compatibilidadProductoses.remove(compatibilidadProducto);
        compatibilidadProducto.setModeloMoto(null);
        return this;
    }

    public MarcaMoto getMarcaMoto() {
        return this.marcaMoto;
    }

    public void setMarcaMoto(MarcaMoto marcaMoto) {
        this.marcaMoto = marcaMoto;
    }

    public ModeloMoto marcaMoto(MarcaMoto marcaMoto) {
        this.setMarcaMoto(marcaMoto);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ModeloMoto)) {
            return false;
        }
        return getId() != null && getId().equals(((ModeloMoto) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ModeloMoto{" +
            "id=" + getId() +
            ", nombreModelo='" + getNombreModelo() + "'" +
            ", cilindraje=" + getCilindraje() +
            "}";
    }
}
