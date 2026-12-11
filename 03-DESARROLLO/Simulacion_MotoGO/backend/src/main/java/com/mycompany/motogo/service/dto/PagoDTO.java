package com.mycompany.motogo.service.dto;

import com.mycompany.motogo.domain.enumeration.EstadoPAGO;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.motogo.domain.Pago} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PagoDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 100)
    private String referenciaPago;

    @NotNull
    private BigDecimal valorPagado;

    @NotNull
    private LocalDate fechaPago;

    @NotNull
    private EstadoPAGO estadoPago;

    private String observaciones;

    @NotNull
    private PedidoDTO pedido;

    @NotNull
    private MetodoPagoDTO metodoPago;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReferenciaPago() {
        return referenciaPago;
    }

    public void setReferenciaPago(String referenciaPago) {
        this.referenciaPago = referenciaPago;
    }

    public BigDecimal getValorPagado() {
        return valorPagado;
    }

    public void setValorPagado(BigDecimal valorPagado) {
        this.valorPagado = valorPagado;
    }

    public LocalDate getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(LocalDate fechaPago) {
        this.fechaPago = fechaPago;
    }

    public EstadoPAGO getEstadoPago() {
        return estadoPago;
    }

    public void setEstadoPago(EstadoPAGO estadoPago) {
        this.estadoPago = estadoPago;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public PedidoDTO getPedido() {
        return pedido;
    }

    public void setPedido(PedidoDTO pedido) {
        this.pedido = pedido;
    }

    public MetodoPagoDTO getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(MetodoPagoDTO metodoPago) {
        this.metodoPago = metodoPago;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PagoDTO)) {
            return false;
        }

        PagoDTO pagoDTO = (PagoDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, pagoDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PagoDTO{" +
            "id=" + getId() +
            ", referenciaPago='" + getReferenciaPago() + "'" +
            ", valorPagado=" + getValorPagado() +
            ", fechaPago='" + getFechaPago() + "'" +
            ", estadoPago='" + getEstadoPago() + "'" +
            ", observaciones='" + getObservaciones() + "'" +
            ", pedido=" + getPedido() +
            ", metodoPago=" + getMetodoPago() +
            "}";
    }
}
