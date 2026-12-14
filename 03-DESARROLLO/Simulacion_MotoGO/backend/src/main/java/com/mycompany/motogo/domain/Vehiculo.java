package com.mycompany.motogo.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * A Vehiculo.
 */
@Entity
@Table(name = "vehiculo")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Vehiculo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 100)
    @Column(name = "placa", length = 100, nullable = false)
    private String placa;

    @NotNull
    @Size(max = 50)
    @Column(name = "marca", length = 50, nullable = false)
    private String marca;

    @NotNull
    @Size(max = 50)
    @Column(name = "modelo", length = 50, nullable = false)
    private String modelo;

    @NotNull
    @Size(max = 30)
    @Column(name = "color", length = 30, nullable = false)
    private String color;

    @Column(name = "anio")
    private Integer anio;

    @Lob
    @Column(name = "tarjeta_propiedad_url", nullable = false)
    private byte[] tarjetaPropiedadUrl;

    @NotNull
    @Column(name = "tarjeta_propiedad_url_content_type", nullable = false)
    private String tarjetaPropiedadUrlContentType;

    @Column(name = "soat_vencimiento")
    private LocalDate soatVencimiento;

    @Column(name = "mecanico_vencimiento")
    private LocalDate mecanicoVencimiento;

    @NotNull
    @Column(name = "activo", nullable = false)
    private Boolean activo;

    @Column(name = "fecha_registro")
    private LocalDate fechaRegistro;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "cliente", "vehiculoses" }, allowSetters = true)
    private Repartidor repartidor;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "vehiculoses" }, allowSetters = true)
    private TipoVehiculo tipoVehiculo;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Vehiculo id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPlaca() {
        return this.placa;
    }

    public Vehiculo placa(String placa) {
        this.setPlaca(placa);
        return this;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return this.marca;
    }

    public Vehiculo marca(String marca) {
        this.setMarca(marca);
        return this;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return this.modelo;
    }

    public Vehiculo modelo(String modelo) {
        this.setModelo(modelo);
        return this;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getColor() {
        return this.color;
    }

    public Vehiculo color(String color) {
        this.setColor(color);
        return this;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Integer getAnio() {
        return this.anio;
    }

    public Vehiculo anio(Integer anio) {
        this.setAnio(anio);
        return this;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public byte[] getTarjetaPropiedadUrl() {
        return this.tarjetaPropiedadUrl;
    }

    public Vehiculo tarjetaPropiedadUrl(byte[] tarjetaPropiedadUrl) {
        this.setTarjetaPropiedadUrl(tarjetaPropiedadUrl);
        return this;
    }

    public void setTarjetaPropiedadUrl(byte[] tarjetaPropiedadUrl) {
        this.tarjetaPropiedadUrl = tarjetaPropiedadUrl;
    }

    public String getTarjetaPropiedadUrlContentType() {
        return this.tarjetaPropiedadUrlContentType;
    }

    public Vehiculo tarjetaPropiedadUrlContentType(String tarjetaPropiedadUrlContentType) {
        this.tarjetaPropiedadUrlContentType = tarjetaPropiedadUrlContentType;
        return this;
    }

    public void setTarjetaPropiedadUrlContentType(String tarjetaPropiedadUrlContentType) {
        this.tarjetaPropiedadUrlContentType = tarjetaPropiedadUrlContentType;
    }

    public LocalDate getSoatVencimiento() {
        return this.soatVencimiento;
    }

    public Vehiculo soatVencimiento(LocalDate soatVencimiento) {
        this.setSoatVencimiento(soatVencimiento);
        return this;
    }

    public void setSoatVencimiento(LocalDate soatVencimiento) {
        this.soatVencimiento = soatVencimiento;
    }

    public LocalDate getMecanicoVencimiento() {
        return this.mecanicoVencimiento;
    }

    public Vehiculo mecanicoVencimiento(LocalDate mecanicoVencimiento) {
        this.setMecanicoVencimiento(mecanicoVencimiento);
        return this;
    }

    public void setMecanicoVencimiento(LocalDate mecanicoVencimiento) {
        this.mecanicoVencimiento = mecanicoVencimiento;
    }

    public Boolean getActivo() {
        return this.activo;
    }

    public Vehiculo activo(Boolean activo) {
        this.setActivo(activo);
        return this;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public LocalDate getFechaRegistro() {
        return this.fechaRegistro;
    }

    public Vehiculo fechaRegistro(LocalDate fechaRegistro) {
        this.setFechaRegistro(fechaRegistro);
        return this;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Repartidor getRepartidor() {
        return this.repartidor;
    }

    public void setRepartidor(Repartidor repartidor) {
        this.repartidor = repartidor;
    }

    public Vehiculo repartidor(Repartidor repartidor) {
        this.setRepartidor(repartidor);
        return this;
    }

    public TipoVehiculo getTipoVehiculo() {
        return this.tipoVehiculo;
    }

    public void setTipoVehiculo(TipoVehiculo tipoVehiculo) {
        this.tipoVehiculo = tipoVehiculo;
    }

    public Vehiculo tipoVehiculo(TipoVehiculo tipoVehiculo) {
        this.setTipoVehiculo(tipoVehiculo);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Vehiculo)) {
            return false;
        }
        return getId() != null && getId().equals(((Vehiculo) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Vehiculo{" +
            "id=" + getId() +
            ", placa='" + getPlaca() + "'" +
            ", marca='" + getMarca() + "'" +
            ", modelo='" + getModelo() + "'" +
            ", color='" + getColor() + "'" +
            ", anio=" + getAnio() +
            ", tarjetaPropiedadUrl='" + getTarjetaPropiedadUrl() + "'" +
            ", tarjetaPropiedadUrlContentType='" + getTarjetaPropiedadUrlContentType() + "'" +
            ", soatVencimiento='" + getSoatVencimiento() + "'" +
            ", mecanicoVencimiento='" + getMecanicoVencimiento() + "'" +
            ", activo='" + getActivo() + "'" +
            ", fechaRegistro='" + getFechaRegistro() + "'" +
            "}";
    }
}
