package com.mycompany.motogo.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mycompany.motogo.domain.enumeration.EstadoPAGO;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * A Pago.
 */
@Entity
@Table(name = "pago")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Pago implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 100)
    @Column(name = "referencia_pago", length = 100, nullable = false)
    private String referenciaPago;

    @NotNull
    @Column(name = "valor_pagado", precision = 21, scale = 2, nullable = false)
    private BigDecimal valorPagado;

    @NotNull
    @Column(name = "fecha_pago", nullable = false)
    private LocalDate fechaPago;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "estado_pago", nullable = false)
    private EstadoPAGO estadoPago;

    @Column(name = "observaciones")
    private String observaciones;

    @JsonIgnoreProperties(value = { "factura", "pago", "cliente", "direccion", "carritoDetalle" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @NotNull
    @JoinColumn(unique = true)
    private Pedido pedido;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "pagoses" }, allowSetters = true)
    private MetodoPago metodoPago;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Pago id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReferenciaPago() {
        return this.referenciaPago;
    }

    public Pago referenciaPago(String referenciaPago) {
        this.setReferenciaPago(referenciaPago);
        return this;
    }

    public void setReferenciaPago(String referenciaPago) {
        this.referenciaPago = referenciaPago;
    }

    public BigDecimal getValorPagado() {
        return this.valorPagado;
    }

    public Pago valorPagado(BigDecimal valorPagado) {
        this.setValorPagado(valorPagado);
        return this;
    }

    public void setValorPagado(BigDecimal valorPagado) {
        this.valorPagado = valorPagado;
    }

    public LocalDate getFechaPago() {
        return this.fechaPago;
    }

    public Pago fechaPago(LocalDate fechaPago) {
        this.setFechaPago(fechaPago);
        return this;
    }

    public void setFechaPago(LocalDate fechaPago) {
        this.fechaPago = fechaPago;
    }

    public EstadoPAGO getEstadoPago() {
        return this.estadoPago;
    }

    public Pago estadoPago(EstadoPAGO estadoPago) {
        this.setEstadoPago(estadoPago);
        return this;
    }

    public void setEstadoPago(EstadoPAGO estadoPago) {
        this.estadoPago = estadoPago;
    }

    public String getObservaciones() {
        return this.observaciones;
    }

    public Pago observaciones(String observaciones) {
        this.setObservaciones(observaciones);
        return this;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Pedido getPedido() {
        return this.pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public Pago pedido(Pedido pedido) {
        this.setPedido(pedido);
        return this;
    }

    public MetodoPago getMetodoPago() {
        return this.metodoPago;
    }

    public void setMetodoPago(MetodoPago metodoPago) {
        this.metodoPago = metodoPago;
    }

    public Pago metodoPago(MetodoPago metodoPago) {
        this.setMetodoPago(metodoPago);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Pago)) {
            return false;
        }
        return getId() != null && getId().equals(((Pago) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Pago{" +
            "id=" + getId() +
            ", referenciaPago='" + getReferenciaPago() + "'" +
            ", valorPagado=" + getValorPagado() +
            ", fechaPago='" + getFechaPago() + "'" +
            ", estadoPago='" + getEstadoPago() + "'" +
            ", observaciones='" + getObservaciones() + "'" +
            "}";
    }
}
