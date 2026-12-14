package com.mycompany.motogo.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

/**
 * A Direccion.
 */
@Entity
@Table(name = "direccion")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Direccion implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 100)
    @Column(name = "tipo_lugar", length = 100, nullable = false)
    private String tipoLugar;

    @NotNull
    @Size(max = 100)
    @Column(name = "direccion", length = 100, nullable = false)
    private String direccion;

    @NotNull
    @Size(max = 50)
    @Column(name = "barrio", length = 50, nullable = false)
    private String barrio;

    @Size(max = 20)
    @Column(name = "codigo_postal", length = 20)
    private String codigoPostal;

    @Size(max = 255)
    @Column(name = "info", length = 255)
    private String info;

    @Column(name = "fecha_registro")
    private LocalDate fechaRegistro;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "direccion")
    @JsonIgnoreProperties(value = { "factura", "pago", "cliente", "direccion", "carritoDetalle" }, allowSetters = true)
    private Set<Pedido> pedidoses = new HashSet<>();

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(
        value = { "user", "direccioneses", "tiendases", "pedidoses", "repartidor", "carrito", "tipoDocumento" },
        allowSetters = true
    )
    private Cliente cliente;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "direccioneses", "departamento" }, allowSetters = true)
    private Ciudad ciudad;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Direccion id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTipoLugar() {
        return this.tipoLugar;
    }

    public Direccion tipoLugar(String tipoLugar) {
        this.setTipoLugar(tipoLugar);
        return this;
    }

    public void setTipoLugar(String tipoLugar) {
        this.tipoLugar = tipoLugar;
    }

    public String getDireccion() {
        return this.direccion;
    }

    public Direccion direccion(String direccion) {
        this.setDireccion(direccion);
        return this;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getBarrio() {
        return this.barrio;
    }

    public Direccion barrio(String barrio) {
        this.setBarrio(barrio);
        return this;
    }

    public void setBarrio(String barrio) {
        this.barrio = barrio;
    }

    public String getCodigoPostal() {
        return this.codigoPostal;
    }

    public Direccion codigoPostal(String codigoPostal) {
        this.setCodigoPostal(codigoPostal);
        return this;
    }

    public void setCodigoPostal(String codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

    public String getInfo() {
        return this.info;
    }

    public Direccion info(String info) {
        this.setInfo(info);
        return this;
    }

    public void setInfo(String info) {
        this.info = info;
    }

    public LocalDate getFechaRegistro() {
        return this.fechaRegistro;
    }

    public Direccion fechaRegistro(LocalDate fechaRegistro) {
        this.setFechaRegistro(fechaRegistro);
        return this;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Set<Pedido> getPedidoses() {
        return this.pedidoses;
    }

    public void setPedidoses(Set<Pedido> pedidos) {
        if (this.pedidoses != null) {
            this.pedidoses.forEach(i -> i.setDireccion(null));
        }
        if (pedidos != null) {
            pedidos.forEach(i -> i.setDireccion(this));
        }
        this.pedidoses = pedidos;
    }

    public Direccion pedidoses(Set<Pedido> pedidos) {
        this.setPedidoses(pedidos);
        return this;
    }

    public Direccion addPedidos(Pedido pedido) {
        this.pedidoses.add(pedido);
        pedido.setDireccion(this);
        return this;
    }

    public Direccion removePedidos(Pedido pedido) {
        this.pedidoses.remove(pedido);
        pedido.setDireccion(null);
        return this;
    }

    public Cliente getCliente() {
        return this.cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Direccion cliente(Cliente cliente) {
        this.setCliente(cliente);
        return this;
    }

    public Ciudad getCiudad() {
        return this.ciudad;
    }

    public void setCiudad(Ciudad ciudad) {
        this.ciudad = ciudad;
    }

    public Direccion ciudad(Ciudad ciudad) {
        this.setCiudad(ciudad);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Direccion)) {
            return false;
        }
        return getId() != null && getId().equals(((Direccion) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Direccion{" +
            "id=" + getId() +
            ", tipoLugar='" + getTipoLugar() + "'" +
            ", direccion='" + getDireccion() + "'" +
            ", barrio='" + getBarrio() + "'" +
            ", codigoPostal='" + getCodigoPostal() + "'" +
            ", info='" + getInfo() + "'" +
            ", fechaRegistro='" + getFechaRegistro() + "'" +
            "}";
    }
}
