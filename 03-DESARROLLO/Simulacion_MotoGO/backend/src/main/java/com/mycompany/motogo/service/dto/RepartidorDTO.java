package com.mycompany.motogo.service.dto;

import com.mycompany.motogo.domain.enumeration.Estado;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.motogo.domain.Repartidor} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RepartidorDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 30)
    private String numLicencia;

    @NotNull
    private LocalDate fechaExpedicionLicencia;

    @NotNull
    private LocalDate fechaVencimientoLicencia;

    @Lob
    private byte[] licenciaUrl;

    private String licenciaUrlContentType;

    private LocalDate fechaSolicitud;

    private LocalDate fechaAprobacion;

    @NotNull
    private Estado estado;

    private String observacion;

    @NotNull
    private ClienteDTO cliente;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumLicencia() {
        return numLicencia;
    }

    public void setNumLicencia(String numLicencia) {
        this.numLicencia = numLicencia;
    }

    public LocalDate getFechaExpedicionLicencia() {
        return fechaExpedicionLicencia;
    }

    public void setFechaExpedicionLicencia(LocalDate fechaExpedicionLicencia) {
        this.fechaExpedicionLicencia = fechaExpedicionLicencia;
    }

    public LocalDate getFechaVencimientoLicencia() {
        return fechaVencimientoLicencia;
    }

    public void setFechaVencimientoLicencia(LocalDate fechaVencimientoLicencia) {
        this.fechaVencimientoLicencia = fechaVencimientoLicencia;
    }

    public byte[] getLicenciaUrl() {
        return licenciaUrl;
    }

    public void setLicenciaUrl(byte[] licenciaUrl) {
        this.licenciaUrl = licenciaUrl;
    }

    public String getLicenciaUrlContentType() {
        return licenciaUrlContentType;
    }

    public void setLicenciaUrlContentType(String licenciaUrlContentType) {
        this.licenciaUrlContentType = licenciaUrlContentType;
    }

    public LocalDate getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(LocalDate fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public LocalDate getFechaAprobacion() {
        return fechaAprobacion;
    }

    public void setFechaAprobacion(LocalDate fechaAprobacion) {
        this.fechaAprobacion = fechaAprobacion;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public ClienteDTO getCliente() {
        return cliente;
    }

    public void setCliente(ClienteDTO cliente) {
        this.cliente = cliente;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RepartidorDTO)) {
            return false;
        }

        RepartidorDTO repartidorDTO = (RepartidorDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, repartidorDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RepartidorDTO{" +
            "id=" + getId() +
            ", numLicencia='" + getNumLicencia() + "'" +
            ", fechaExpedicionLicencia='" + getFechaExpedicionLicencia() + "'" +
            ", fechaVencimientoLicencia='" + getFechaVencimientoLicencia() + "'" +
            ", licenciaUrl='" + getLicenciaUrl() + "'" +
            ", fechaSolicitud='" + getFechaSolicitud() + "'" +
            ", fechaAprobacion='" + getFechaAprobacion() + "'" +
            ", estado='" + getEstado() + "'" +
            ", observacion='" + getObservacion() + "'" +
            ", cliente=" + getCliente() +
            "}";
    }
}
