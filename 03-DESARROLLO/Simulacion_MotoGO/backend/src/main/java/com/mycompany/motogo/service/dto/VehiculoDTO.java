package com.mycompany.motogo.service.dto;

import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.motogo.domain.Vehiculo} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class VehiculoDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 100)
    private String placa;

    @NotNull
    @Size(max = 50)
    private String marca;

    @NotNull
    @Size(max = 50)
    private String modelo;

    @NotNull
    @Size(max = 30)
    private String color;

    private Integer anio;

    @Lob
    private byte[] tarjetaPropiedadUrl;

    private String tarjetaPropiedadUrlContentType;

    private LocalDate soatVencimiento;

    private LocalDate mecanicoVencimiento;

    @NotNull
    private Boolean activo;

    private LocalDate fechaRegistro;

    @NotNull
    private RepartidorDTO repartidor;

    @NotNull
    private TipoVehiculoDTO tipoVehiculo;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public byte[] getTarjetaPropiedadUrl() {
        return tarjetaPropiedadUrl;
    }

    public void setTarjetaPropiedadUrl(byte[] tarjetaPropiedadUrl) {
        this.tarjetaPropiedadUrl = tarjetaPropiedadUrl;
    }

    public String getTarjetaPropiedadUrlContentType() {
        return tarjetaPropiedadUrlContentType;
    }

    public void setTarjetaPropiedadUrlContentType(String tarjetaPropiedadUrlContentType) {
        this.tarjetaPropiedadUrlContentType = tarjetaPropiedadUrlContentType;
    }

    public LocalDate getSoatVencimiento() {
        return soatVencimiento;
    }

    public void setSoatVencimiento(LocalDate soatVencimiento) {
        this.soatVencimiento = soatVencimiento;
    }

    public LocalDate getMecanicoVencimiento() {
        return mecanicoVencimiento;
    }

    public void setMecanicoVencimiento(LocalDate mecanicoVencimiento) {
        this.mecanicoVencimiento = mecanicoVencimiento;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public RepartidorDTO getRepartidor() {
        return repartidor;
    }

    public void setRepartidor(RepartidorDTO repartidor) {
        this.repartidor = repartidor;
    }

    public TipoVehiculoDTO getTipoVehiculo() {
        return tipoVehiculo;
    }

    public void setTipoVehiculo(TipoVehiculoDTO tipoVehiculo) {
        this.tipoVehiculo = tipoVehiculo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof VehiculoDTO)) {
            return false;
        }

        VehiculoDTO vehiculoDTO = (VehiculoDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, vehiculoDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "VehiculoDTO{" +
            "id=" + getId() +
            ", placa='" + getPlaca() + "'" +
            ", marca='" + getMarca() + "'" +
            ", modelo='" + getModelo() + "'" +
            ", color='" + getColor() + "'" +
            ", anio=" + getAnio() +
            ", tarjetaPropiedadUrl='" + getTarjetaPropiedadUrl() + "'" +
            ", soatVencimiento='" + getSoatVencimiento() + "'" +
            ", mecanicoVencimiento='" + getMecanicoVencimiento() + "'" +
            ", activo='" + getActivo() + "'" +
            ", fechaRegistro='" + getFechaRegistro() + "'" +
            ", repartidor=" + getRepartidor() +
            ", tipoVehiculo=" + getTipoVehiculo() +
            "}";
    }
}
