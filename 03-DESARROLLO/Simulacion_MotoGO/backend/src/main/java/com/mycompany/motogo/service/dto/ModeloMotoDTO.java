package com.mycompany.motogo.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.motogo.domain.ModeloMoto} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ModeloMotoDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 100)
    private String nombreModelo;

    @NotNull
    private Integer cilindraje;

    @NotNull
    private MarcaMotoDTO marcaMoto;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreModelo() {
        return nombreModelo;
    }

    public void setNombreModelo(String nombreModelo) {
        this.nombreModelo = nombreModelo;
    }

    public Integer getCilindraje() {
        return cilindraje;
    }

    public void setCilindraje(Integer cilindraje) {
        this.cilindraje = cilindraje;
    }

    public MarcaMotoDTO getMarcaMoto() {
        return marcaMoto;
    }

    public void setMarcaMoto(MarcaMotoDTO marcaMoto) {
        this.marcaMoto = marcaMoto;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ModeloMotoDTO)) {
            return false;
        }

        ModeloMotoDTO modeloMotoDTO = (ModeloMotoDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, modeloMotoDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ModeloMotoDTO{" +
            "id=" + getId() +
            ", nombreModelo='" + getNombreModelo() + "'" +
            ", cilindraje=" + getCilindraje() +
            ", marcaMoto=" + getMarcaMoto() +
            "}";
    }
}
