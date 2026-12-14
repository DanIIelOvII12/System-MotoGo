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
 * A Repartidor.
 */
@Entity
@Table(name = "repartidor")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Repartidor implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 30)
    @Column(name = "num_licencia", length = 30, nullable = false)
    private String numLicencia;

    @NotNull
    @Column(name = "fecha_expedicion_licencia", nullable = false)
    private LocalDate fechaExpedicionLicencia;

    @NotNull
    @Column(name = "fecha_vencimiento_licencia", nullable = false)
    private LocalDate fechaVencimientoLicencia;

    @Lob
    @Column(name = "licencia_url", nullable = false)
    private byte[] licenciaUrl;

    @NotNull
    @Column(name = "licencia_url_content_type", nullable = false)
    private String licenciaUrlContentType;

    @Column(name = "fecha_solicitud")
    private LocalDate fechaSolicitud;

    @Column(name = "fecha_aprobacion")
    private LocalDate fechaAprobacion;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private Estado estado;

    @Column(name = "observacion")
    private String observacion;

    @JsonIgnoreProperties(
        value = { "user", "direccioneses", "tiendases", "pedidoses", "repartidor", "carrito", "tipoDocumento" },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @NotNull
    @JoinColumn(unique = true)
    private Cliente cliente;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "repartidor")
    @JsonIgnoreProperties(value = { "repartidor", "tipoVehiculo" }, allowSetters = true)
    private Set<Vehiculo> vehiculoses = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Repartidor id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumLicencia() {
        return this.numLicencia;
    }

    public Repartidor numLicencia(String numLicencia) {
        this.setNumLicencia(numLicencia);
        return this;
    }

    public void setNumLicencia(String numLicencia) {
        this.numLicencia = numLicencia;
    }

    public LocalDate getFechaExpedicionLicencia() {
        return this.fechaExpedicionLicencia;
    }

    public Repartidor fechaExpedicionLicencia(LocalDate fechaExpedicionLicencia) {
        this.setFechaExpedicionLicencia(fechaExpedicionLicencia);
        return this;
    }

    public void setFechaExpedicionLicencia(LocalDate fechaExpedicionLicencia) {
        this.fechaExpedicionLicencia = fechaExpedicionLicencia;
    }

    public LocalDate getFechaVencimientoLicencia() {
        return this.fechaVencimientoLicencia;
    }

    public Repartidor fechaVencimientoLicencia(LocalDate fechaVencimientoLicencia) {
        this.setFechaVencimientoLicencia(fechaVencimientoLicencia);
        return this;
    }

    public void setFechaVencimientoLicencia(LocalDate fechaVencimientoLicencia) {
        this.fechaVencimientoLicencia = fechaVencimientoLicencia;
    }

    public byte[] getLicenciaUrl() {
        return this.licenciaUrl;
    }

    public Repartidor licenciaUrl(byte[] licenciaUrl) {
        this.setLicenciaUrl(licenciaUrl);
        return this;
    }

    public void setLicenciaUrl(byte[] licenciaUrl) {
        this.licenciaUrl = licenciaUrl;
    }

    public String getLicenciaUrlContentType() {
        return this.licenciaUrlContentType;
    }

    public Repartidor licenciaUrlContentType(String licenciaUrlContentType) {
        this.licenciaUrlContentType = licenciaUrlContentType;
        return this;
    }

    public void setLicenciaUrlContentType(String licenciaUrlContentType) {
        this.licenciaUrlContentType = licenciaUrlContentType;
    }

    public LocalDate getFechaSolicitud() {
        return this.fechaSolicitud;
    }

    public Repartidor fechaSolicitud(LocalDate fechaSolicitud) {
        this.setFechaSolicitud(fechaSolicitud);
        return this;
    }

    public void setFechaSolicitud(LocalDate fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public LocalDate getFechaAprobacion() {
        return this.fechaAprobacion;
    }

    public Repartidor fechaAprobacion(LocalDate fechaAprobacion) {
        this.setFechaAprobacion(fechaAprobacion);
        return this;
    }

    public void setFechaAprobacion(LocalDate fechaAprobacion) {
        this.fechaAprobacion = fechaAprobacion;
    }

    public Estado getEstado() {
        return this.estado;
    }

    public Repartidor estado(Estado estado) {
        this.setEstado(estado);
        return this;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public String getObservacion() {
        return this.observacion;
    }

    public Repartidor observacion(String observacion) {
        this.setObservacion(observacion);
        return this;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Cliente getCliente() {
        return this.cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Repartidor cliente(Cliente cliente) {
        this.setCliente(cliente);
        return this;
    }

    public Set<Vehiculo> getVehiculoses() {
        return this.vehiculoses;
    }

    public void setVehiculoses(Set<Vehiculo> vehiculos) {
        if (this.vehiculoses != null) {
            this.vehiculoses.forEach(i -> i.setRepartidor(null));
        }
        if (vehiculos != null) {
            vehiculos.forEach(i -> i.setRepartidor(this));
        }
        this.vehiculoses = vehiculos;
    }

    public Repartidor vehiculoses(Set<Vehiculo> vehiculos) {
        this.setVehiculoses(vehiculos);
        return this;
    }

    public Repartidor addVehiculos(Vehiculo vehiculo) {
        this.vehiculoses.add(vehiculo);
        vehiculo.setRepartidor(this);
        return this;
    }

    public Repartidor removeVehiculos(Vehiculo vehiculo) {
        this.vehiculoses.remove(vehiculo);
        vehiculo.setRepartidor(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Repartidor)) {
            return false;
        }
        return getId() != null && getId().equals(((Repartidor) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Repartidor{" +
            "id=" + getId() +
            ", numLicencia='" + getNumLicencia() + "'" +
            ", fechaExpedicionLicencia='" + getFechaExpedicionLicencia() + "'" +
            ", fechaVencimientoLicencia='" + getFechaVencimientoLicencia() + "'" +
            ", licenciaUrl='" + getLicenciaUrl() + "'" +
            ", licenciaUrlContentType='" + getLicenciaUrlContentType() + "'" +
            ", fechaSolicitud='" + getFechaSolicitud() + "'" +
            ", fechaAprobacion='" + getFechaAprobacion() + "'" +
            ", estado='" + getEstado() + "'" +
            ", observacion='" + getObservacion() + "'" +
            "}";
    }
}
