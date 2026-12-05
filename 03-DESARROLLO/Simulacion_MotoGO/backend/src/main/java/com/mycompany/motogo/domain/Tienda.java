package com.mycompany.motogo.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mycompany.motogo.domain.enumeration.Estado;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

/**
 * A Tienda.
 */
@Entity
@Table(name = "tienda")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Tienda implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 500)
    @Column(name = "nom_tienda", length = 500, nullable = false)
    private String nomTienda;

    @NotNull
    @Size(max = 30)
    @Column(name = "nit", length = 30, nullable = false)
    private String nit;

    @Column(name = "descripcion")
    private String descripcion;

    @Lob
    @Column(name = "logo_url")
    private byte[] logoUrl;

    @Column(name = "logo_url_content_type")
    private String logoUrlContentType;

    @NotNull
    @Size(max = 20)
    @Column(name = "tel_tienda", length = 20, nullable = false)
    private String telTienda;

    @NotNull
    @Size(max = 100)
    @Column(name = "correo_tienda", length = 100, nullable = false)
    private String correoTienda;

    @NotNull
    @Size(max = 255)
    @Column(name = "direccion_tienda", length = 255, nullable = false)
    private String direccionTienda;

    @NotNull
    @Size(max = 100)
    @Column(name = "ciudad_tienda", length = 100, nullable = false)
    private String ciudadTienda;

    @NotNull
    @Size(max = 100)
    @Column(name = "departamento_tienda", length = 100, nullable = false)
    private String departamentoTienda;

    @Column(name = "fecha_solicitud")
    private LocalDate fechaSolicitud;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private Estado estado;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "tienda")
    @JsonIgnoreProperties(value = { "carritoDetalleses", "tienda", "producto" }, allowSetters = true)
    private Set<TiendaProducto> tiendaProductoses = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "tienda")
    @JsonIgnoreProperties(value = { "tienda", "categoriaProducto" }, allowSetters = true)
    private Set<TiendaCategoria> tiendaCategoriases = new HashSet<>();

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(
        value = { "user", "direccioneses", "tiendases", "pedidoses", "repartidor", "carrito", "tipoDocumento" },
        allowSetters = true
    )
    private Cliente cliente;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Tienda id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomTienda() {
        return this.nomTienda;
    }

    public Tienda nomTienda(String nomTienda) {
        this.setNomTienda(nomTienda);
        return this;
    }

    public void setNomTienda(String nomTienda) {
        this.nomTienda = nomTienda;
    }

    public String getNit() {
        return this.nit;
    }

    public Tienda nit(String nit) {
        this.setNit(nit);
        return this;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getDescripcion() {
        return this.descripcion;
    }

    public Tienda descripcion(String descripcion) {
        this.setDescripcion(descripcion);
        return this;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public byte[] getLogoUrl() {
        return this.logoUrl;
    }

    public Tienda logoUrl(byte[] logoUrl) {
        this.setLogoUrl(logoUrl);
        return this;
    }

    public void setLogoUrl(byte[] logoUrl) {
        this.logoUrl = logoUrl;
    }

    public String getLogoUrlContentType() {
        return this.logoUrlContentType;
    }

    public Tienda logoUrlContentType(String logoUrlContentType) {
        this.logoUrlContentType = logoUrlContentType;
        return this;
    }

    public void setLogoUrlContentType(String logoUrlContentType) {
        this.logoUrlContentType = logoUrlContentType;
    }

    public String getTelTienda() {
        return this.telTienda;
    }

    public Tienda telTienda(String telTienda) {
        this.setTelTienda(telTienda);
        return this;
    }

    public void setTelTienda(String telTienda) {
        this.telTienda = telTienda;
    }

    public String getCorreoTienda() {
        return this.correoTienda;
    }

    public Tienda correoTienda(String correoTienda) {
        this.setCorreoTienda(correoTienda);
        return this;
    }

    public void setCorreoTienda(String correoTienda) {
        this.correoTienda = correoTienda;
    }

    public String getDireccionTienda() {
        return this.direccionTienda;
    }

    public Tienda direccionTienda(String direccionTienda) {
        this.setDireccionTienda(direccionTienda);
        return this;
    }

    public void setDireccionTienda(String direccionTienda) {
        this.direccionTienda = direccionTienda;
    }

    public String getCiudadTienda() {
        return this.ciudadTienda;
    }

    public Tienda ciudadTienda(String ciudadTienda) {
        this.setCiudadTienda(ciudadTienda);
        return this;
    }

    public void setCiudadTienda(String ciudadTienda) {
        this.ciudadTienda = ciudadTienda;
    }

    public String getDepartamentoTienda() {
        return this.departamentoTienda;
    }

    public Tienda departamentoTienda(String departamentoTienda) {
        this.setDepartamentoTienda(departamentoTienda);
        return this;
    }

    public void setDepartamentoTienda(String departamentoTienda) {
        this.departamentoTienda = departamentoTienda;
    }

    public LocalDate getFechaSolicitud() {
        return this.fechaSolicitud;
    }

    public Tienda fechaSolicitud(LocalDate fechaSolicitud) {
        this.setFechaSolicitud(fechaSolicitud);
        return this;
    }

    public void setFechaSolicitud(LocalDate fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public Estado getEstado() {
        return this.estado;
    }

    public Tienda estado(Estado estado) {
        this.setEstado(estado);
        return this;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public Set<TiendaProducto> getTiendaProductoses() {
        return this.tiendaProductoses;
    }

    public void setTiendaProductoses(Set<TiendaProducto> tiendaProductos) {
        if (this.tiendaProductoses != null) {
            this.tiendaProductoses.forEach(i -> i.setTienda(null));
        }
        if (tiendaProductos != null) {
            tiendaProductos.forEach(i -> i.setTienda(this));
        }
        this.tiendaProductoses = tiendaProductos;
    }

    public Tienda tiendaProductoses(Set<TiendaProducto> tiendaProductos) {
        this.setTiendaProductoses(tiendaProductos);
        return this;
    }

    public Tienda addTiendaProductos(TiendaProducto tiendaProducto) {
        this.tiendaProductoses.add(tiendaProducto);
        tiendaProducto.setTienda(this);
        return this;
    }

    public Tienda removeTiendaProductos(TiendaProducto tiendaProducto) {
        this.tiendaProductoses.remove(tiendaProducto);
        tiendaProducto.setTienda(null);
        return this;
    }

    public Set<TiendaCategoria> getTiendaCategoriases() {
        return this.tiendaCategoriases;
    }

    public void setTiendaCategoriases(Set<TiendaCategoria> tiendaCategorias) {
        if (this.tiendaCategoriases != null) {
            this.tiendaCategoriases.forEach(i -> i.setTienda(null));
        }
        if (tiendaCategorias != null) {
            tiendaCategorias.forEach(i -> i.setTienda(this));
        }
        this.tiendaCategoriases = tiendaCategorias;
    }

    public Tienda tiendaCategoriases(Set<TiendaCategoria> tiendaCategorias) {
        this.setTiendaCategoriases(tiendaCategorias);
        return this;
    }

    public Tienda addTiendaCategorias(TiendaCategoria tiendaCategoria) {
        this.tiendaCategoriases.add(tiendaCategoria);
        tiendaCategoria.setTienda(this);
        return this;
    }

    public Tienda removeTiendaCategorias(TiendaCategoria tiendaCategoria) {
        this.tiendaCategoriases.remove(tiendaCategoria);
        tiendaCategoria.setTienda(null);
        return this;
    }

    public Cliente getCliente() {
        return this.cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Tienda cliente(Cliente cliente) {
        this.setCliente(cliente);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Tienda)) {
            return false;
        }
        return getId() != null && getId().equals(((Tienda) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Tienda{" +
            "id=" + getId() +
            ", nomTienda='" + getNomTienda() + "'" +
            ", nit='" + getNit() + "'" +
            ", descripcion='" + getDescripcion() + "'" +
            ", logoUrl='" + getLogoUrl() + "'" +
            ", logoUrlContentType='" + getLogoUrlContentType() + "'" +
            ", telTienda='" + getTelTienda() + "'" +
            ", correoTienda='" + getCorreoTienda() + "'" +
            ", direccionTienda='" + getDireccionTienda() + "'" +
            ", ciudadTienda='" + getCiudadTienda() + "'" +
            ", departamentoTienda='" + getDepartamentoTienda() + "'" +
            ", fechaSolicitud='" + getFechaSolicitud() + "'" +
            ", estado='" + getEstado() + "'" +
            "}";
    }
}
