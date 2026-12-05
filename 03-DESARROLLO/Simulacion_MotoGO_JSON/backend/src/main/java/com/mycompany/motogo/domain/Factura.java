package com.mycompany.motogo.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * A Factura.
 */
@Entity
@Table(name = "factura")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Factura implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 50)
    @Column(name = "num_factura", length = 50, nullable = false)
    private String numFactura;

    @NotNull
    @Column(name = "fecha_emision", nullable = false)
    private LocalDate fechaEmision;

    @NotNull
    @Column(name = "subtotal", precision = 21, scale = 2, nullable = false)
    private BigDecimal subtotal;

    @Column(name = "impuestos", precision = 21, scale = 2)
    private BigDecimal impuestos;

    @Column(name = "costo_envio", precision = 21, scale = 2)
    private BigDecimal costoEnvio;

    @NotNull
    @Column(name = "total", precision = 21, scale = 2, nullable = false)
    private BigDecimal total;

    @Lob
    @Column(name = "url_pdf")
    private byte[] urlPdf;

    @Column(name = "url_pdf_content_type")
    private String urlPdfContentType;

    @JsonIgnoreProperties(value = { "factura", "pago", "cliente", "direccion", "carritoDetalle" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @NotNull
    @JoinColumn(unique = true)
    private Pedido pedido;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Factura id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumFactura() {
        return this.numFactura;
    }

    public Factura numFactura(String numFactura) {
        this.setNumFactura(numFactura);
        return this;
    }

    public void setNumFactura(String numFactura) {
        this.numFactura = numFactura;
    }

    public LocalDate getFechaEmision() {
        return this.fechaEmision;
    }

    public Factura fechaEmision(LocalDate fechaEmision) {
        this.setFechaEmision(fechaEmision);
        return this;
    }

    public void setFechaEmision(LocalDate fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public BigDecimal getSubtotal() {
        return this.subtotal;
    }

    public Factura subtotal(BigDecimal subtotal) {
        this.setSubtotal(subtotal);
        return this;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public BigDecimal getImpuestos() {
        return this.impuestos;
    }

    public Factura impuestos(BigDecimal impuestos) {
        this.setImpuestos(impuestos);
        return this;
    }

    public void setImpuestos(BigDecimal impuestos) {
        this.impuestos = impuestos;
    }

    public BigDecimal getCostoEnvio() {
        return this.costoEnvio;
    }

    public Factura costoEnvio(BigDecimal costoEnvio) {
        this.setCostoEnvio(costoEnvio);
        return this;
    }

    public void setCostoEnvio(BigDecimal costoEnvio) {
        this.costoEnvio = costoEnvio;
    }

    public BigDecimal getTotal() {
        return this.total;
    }

    public Factura total(BigDecimal total) {
        this.setTotal(total);
        return this;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public byte[] getUrlPdf() {
        return this.urlPdf;
    }

    public Factura urlPdf(byte[] urlPdf) {
        this.setUrlPdf(urlPdf);
        return this;
    }

    public void setUrlPdf(byte[] urlPdf) {
        this.urlPdf = urlPdf;
    }

    public String getUrlPdfContentType() {
        return this.urlPdfContentType;
    }

    public Factura urlPdfContentType(String urlPdfContentType) {
        this.urlPdfContentType = urlPdfContentType;
        return this;
    }

    public void setUrlPdfContentType(String urlPdfContentType) {
        this.urlPdfContentType = urlPdfContentType;
    }

    public Pedido getPedido() {
        return this.pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public Factura pedido(Pedido pedido) {
        this.setPedido(pedido);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Factura)) {
            return false;
        }
        return getId() != null && getId().equals(((Factura) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Factura{" +
            "id=" + getId() +
            ", numFactura='" + getNumFactura() + "'" +
            ", fechaEmision='" + getFechaEmision() + "'" +
            ", subtotal=" + getSubtotal() +
            ", impuestos=" + getImpuestos() +
            ", costoEnvio=" + getCostoEnvio() +
            ", total=" + getTotal() +
            ", urlPdf='" + getUrlPdf() + "'" +
            ", urlPdfContentType='" + getUrlPdfContentType() + "'" +
            "}";
    }
}
