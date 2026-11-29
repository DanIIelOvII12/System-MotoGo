package com.mycompany.motogo.service.dto;

import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.motogo.domain.Factura} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class FacturaDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 50)
    private String numFactura;

    @NotNull
    private LocalDate fechaEmision;

    @NotNull
    private BigDecimal subtotal;

    private BigDecimal impuestos;

    private BigDecimal costoEnvio;

    @NotNull
    private BigDecimal total;

    @Lob
    private byte[] urlPdf;

    private String urlPdfContentType;

    @NotNull
    private PedidoDTO pedido;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumFactura() {
        return numFactura;
    }

    public void setNumFactura(String numFactura) {
        this.numFactura = numFactura;
    }

    public LocalDate getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(LocalDate fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public BigDecimal getImpuestos() {
        return impuestos;
    }

    public void setImpuestos(BigDecimal impuestos) {
        this.impuestos = impuestos;
    }

    public BigDecimal getCostoEnvio() {
        return costoEnvio;
    }

    public void setCostoEnvio(BigDecimal costoEnvio) {
        this.costoEnvio = costoEnvio;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public byte[] getUrlPdf() {
        return urlPdf;
    }

    public void setUrlPdf(byte[] urlPdf) {
        this.urlPdf = urlPdf;
    }

    public String getUrlPdfContentType() {
        return urlPdfContentType;
    }

    public void setUrlPdfContentType(String urlPdfContentType) {
        this.urlPdfContentType = urlPdfContentType;
    }

    public PedidoDTO getPedido() {
        return pedido;
    }

    public void setPedido(PedidoDTO pedido) {
        this.pedido = pedido;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FacturaDTO)) {
            return false;
        }

        FacturaDTO facturaDTO = (FacturaDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, facturaDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "FacturaDTO{" +
            "id=" + getId() +
            ", numFactura='" + getNumFactura() + "'" +
            ", fechaEmision='" + getFechaEmision() + "'" +
            ", subtotal=" + getSubtotal() +
            ", impuestos=" + getImpuestos() +
            ", costoEnvio=" + getCostoEnvio() +
            ", total=" + getTotal() +
            ", urlPdf='" + getUrlPdf() + "'" +
            ", pedido=" + getPedido() +
            "}";
    }
}
