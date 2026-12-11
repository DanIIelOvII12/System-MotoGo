package com.mycompany.motogo.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.motogo.domain.TipoVehiculo} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TipoVehiculoDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 50)
    private String nomVehiculo;

    @NotNull
    private Boolean activo;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomVehiculo() {
        return nomVehiculo;
    }

    public void setNomVehiculo(String nomVehiculo) {
        this.nomVehiculo = nomVehiculo;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TipoVehiculoDTO)) {
            return false;
        }

        TipoVehiculoDTO tipoVehiculoDTO = (TipoVehiculoDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, tipoVehiculoDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TipoVehiculoDTO{" +
            "id=" + getId() +
            ", nomVehiculo='" + getNomVehiculo() + "'" +
            ", activo='" + getActivo() + "'" +
            "}";
    }
}
