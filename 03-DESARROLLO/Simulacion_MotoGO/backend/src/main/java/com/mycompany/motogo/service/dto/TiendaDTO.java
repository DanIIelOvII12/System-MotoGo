package com.mycompany.motogo.service.dto;

import com.mycompany.motogo.domain.enumeration.Estado;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.motogo.domain.Tienda} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TiendaDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 500)
    private String nomTienda;

    @NotNull
    @Size(max = 30)
    private String nit;

    private String descripcion;

    @Lob
    private byte[] logoUrl;

    private String logoUrlContentType;

    @NotNull
    @Size(max = 20)
    private String telTienda;

    @NotNull
    @Size(max = 100)
    private String correoTienda;

    @NotNull
    @Size(max = 255)
    private String direccionTienda;

    @NotNull
    @Size(max = 100)
    private String ciudadTienda;

    @NotNull
    @Size(max = 100)
    private String departamentoTienda;

    private LocalDate fechaSolicitud;

    @NotNull
    private Estado estado;

    @NotNull
    private ClienteDTO cliente;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomTienda() {
        return nomTienda;
    }

    public void setNomTienda(String nomTienda) {
        this.nomTienda = nomTienda;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public byte[] getLogoUrl() {
        return logoUrl;
    }

    public void setLogoUrl(byte[] logoUrl) {
        this.logoUrl = logoUrl;
    }

    public String getLogoUrlContentType() {
        return logoUrlContentType;
    }

    public void setLogoUrlContentType(String logoUrlContentType) {
        this.logoUrlContentType = logoUrlContentType;
    }

    public String getTelTienda() {
        return telTienda;
    }

    public void setTelTienda(String telTienda) {
        this.telTienda = telTienda;
    }

    public String getCorreoTienda() {
        return correoTienda;
    }

    public void setCorreoTienda(String correoTienda) {
        this.correoTienda = correoTienda;
    }

    public String getDireccionTienda() {
        return direccionTienda;
    }

    public void setDireccionTienda(String direccionTienda) {
        this.direccionTienda = direccionTienda;
    }

    public String getCiudadTienda() {
        return ciudadTienda;
    }

    public void setCiudadTienda(String ciudadTienda) {
        this.ciudadTienda = ciudadTienda;
    }

    public String getDepartamentoTienda() {
        return departamentoTienda;
    }

    public void setDepartamentoTienda(String departamentoTienda) {
        this.departamentoTienda = departamentoTienda;
    }

    public LocalDate getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(LocalDate fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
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
        if (!(o instanceof TiendaDTO)) {
            return false;
        }

        TiendaDTO tiendaDTO = (TiendaDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, tiendaDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TiendaDTO{" +
            "id=" + getId() +
            ", nomTienda='" + getNomTienda() + "'" +
            ", nit='" + getNit() + "'" +
            ", descripcion='" + getDescripcion() + "'" +
            ", logoUrl='" + getLogoUrl() + "'" +
            ", telTienda='" + getTelTienda() + "'" +
            ", correoTienda='" + getCorreoTienda() + "'" +
            ", direccionTienda='" + getDireccionTienda() + "'" +
            ", ciudadTienda='" + getCiudadTienda() + "'" +
            ", departamentoTienda='" + getDepartamentoTienda() + "'" +
            ", fechaSolicitud='" + getFechaSolicitud() + "'" +
            ", estado='" + getEstado() + "'" +
            ", cliente=" + getCliente() +
            "}";
    }
}
