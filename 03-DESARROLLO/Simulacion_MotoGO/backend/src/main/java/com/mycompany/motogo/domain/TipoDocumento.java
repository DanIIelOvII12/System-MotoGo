package com.mycompany.motogo.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mycompany.motogo.domain.enumeration.Estado;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 * A TipoDocumento.
 */
@Entity
@Table(name = "tipo_documento")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TipoDocumento implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 50)
    @Column(name = "nombre", length = 50, nullable = false)
    private String nombre;

    @NotNull
    @Size(max = 10)
    @Column(name = "abreviatura", length = 10, nullable = false)
    private String abreviatura;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private Estado estado;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "tipoDocumento")
    @JsonIgnoreProperties(
        value = { "user", "direccioneses", "tiendases", "pedidoses", "repartidor", "carrito", "tipoDocumento" },
        allowSetters = true
    )
    private Set<Cliente> clienteses = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public TipoDocumento id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return this.nombre;
    }

    public TipoDocumento nombre(String nombre) {
        this.setNombre(nombre);
        return this;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getAbreviatura() {
        return this.abreviatura;
    }

    public TipoDocumento abreviatura(String abreviatura) {
        this.setAbreviatura(abreviatura);
        return this;
    }

    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }

    public Estado getEstado() {
        return this.estado;
    }

    public TipoDocumento estado(Estado estado) {
        this.setEstado(estado);
        return this;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public Set<Cliente> getClienteses() {
        return this.clienteses;
    }

    public void setClienteses(Set<Cliente> clientes) {
        if (this.clienteses != null) {
            this.clienteses.forEach(i -> i.setTipoDocumento(null));
        }
        if (clientes != null) {
            clientes.forEach(i -> i.setTipoDocumento(this));
        }
        this.clienteses = clientes;
    }

    public TipoDocumento clienteses(Set<Cliente> clientes) {
        this.setClienteses(clientes);
        return this;
    }

    public TipoDocumento addClientes(Cliente cliente) {
        this.clienteses.add(cliente);
        cliente.setTipoDocumento(this);
        return this;
    }

    public TipoDocumento removeClientes(Cliente cliente) {
        this.clienteses.remove(cliente);
        cliente.setTipoDocumento(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TipoDocumento)) {
            return false;
        }
        return getId() != null && getId().equals(((TipoDocumento) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TipoDocumento{" +
            "id=" + getId() +
            ", nombre='" + getNombre() + "'" +
            ", abreviatura='" + getAbreviatura() + "'" +
            ", estado='" + getEstado() + "'" +
            "}";
    }
}
