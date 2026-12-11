package com.mycompany.motogo.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 * A Cliente.
 */
@Entity
@Table(name = "cliente")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Cliente implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 30)
    @Column(name = "numero_documento", length = 30, nullable = false)
    private String numeroDocumento;

    @NotNull
    @Size(max = 100)
    @Column(name = "nombres", length = 100, nullable = false)
    private String nombres;

    @NotNull
    @Size(max = 100)
    @Column(name = "apellidos", length = 100, nullable = false)
    private String apellidos;

    @NotNull
    @Size(max = 20)
    @Column(name = "telefono", length = 20, nullable = false)
    private String telefono;

    @Lob
    @Column(name = "foto_perfil")
    private byte[] fotoPerfil;

    @Column(name = "foto_perfil_content_type")
    private String fotoPerfilContentType;

    @NotNull
    @Column(name = "activo", nullable = false)
    private Boolean activo;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @NotNull
    @JoinColumn(unique = true)
    private User user;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "cliente")
    @JsonIgnoreProperties(value = { "pedidoses", "cliente", "ciudad" }, allowSetters = true)
    private Set<Direccion> direccioneses = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "cliente")
    @JsonIgnoreProperties(value = { "tiendaProductoses", "tiendaCategoriases", "cliente" }, allowSetters = true)
    private Set<Tienda> tiendases = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "cliente")
    @JsonIgnoreProperties(value = { "factura", "pago", "cliente", "direccion", "carritoDetalle" }, allowSetters = true)
    private Set<Pedido> pedidoses = new HashSet<>();

    @JsonIgnoreProperties(value = { "cliente", "vehiculoses" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "cliente")
    private Repartidor repartidor;

    @JsonIgnoreProperties(value = { "cliente", "carritoDetalleses" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "cliente")
    private Carrito carrito;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "clienteses" }, allowSetters = true)
    private TipoDocumento tipoDocumento;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Cliente id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumeroDocumento() {
        return this.numeroDocumento;
    }

    public Cliente numeroDocumento(String numeroDocumento) {
        this.setNumeroDocumento(numeroDocumento);
        return this;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public String getNombres() {
        return this.nombres;
    }

    public Cliente nombres(String nombres) {
        this.setNombres(nombres);
        return this;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return this.apellidos;
    }

    public Cliente apellidos(String apellidos) {
        this.setApellidos(apellidos);
        return this;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getTelefono() {
        return this.telefono;
    }

    public Cliente telefono(String telefono) {
        this.setTelefono(telefono);
        return this;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public byte[] getFotoPerfil() {
        return this.fotoPerfil;
    }

    public Cliente fotoPerfil(byte[] fotoPerfil) {
        this.setFotoPerfil(fotoPerfil);
        return this;
    }

    public void setFotoPerfil(byte[] fotoPerfil) {
        this.fotoPerfil = fotoPerfil;
    }

    public String getFotoPerfilContentType() {
        return this.fotoPerfilContentType;
    }

    public Cliente fotoPerfilContentType(String fotoPerfilContentType) {
        this.fotoPerfilContentType = fotoPerfilContentType;
        return this;
    }

    public void setFotoPerfilContentType(String fotoPerfilContentType) {
        this.fotoPerfilContentType = fotoPerfilContentType;
    }

    public Boolean getActivo() {
        return this.activo;
    }

    public Cliente activo(Boolean activo) {
        this.setActivo(activo);
        return this;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public User getUser() {
        return this.user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Cliente user(User user) {
        this.setUser(user);
        return this;
    }

    public Set<Direccion> getDireccioneses() {
        return this.direccioneses;
    }

    public void setDireccioneses(Set<Direccion> direccions) {
        if (this.direccioneses != null) {
            this.direccioneses.forEach(i -> i.setCliente(null));
        }
        if (direccions != null) {
            direccions.forEach(i -> i.setCliente(this));
        }
        this.direccioneses = direccions;
    }

    public Cliente direccioneses(Set<Direccion> direccions) {
        this.setDireccioneses(direccions);
        return this;
    }

    public Cliente addDirecciones(Direccion direccion) {
        this.direccioneses.add(direccion);
        direccion.setCliente(this);
        return this;
    }

    public Cliente removeDirecciones(Direccion direccion) {
        this.direccioneses.remove(direccion);
        direccion.setCliente(null);
        return this;
    }

    public Set<Tienda> getTiendases() {
        return this.tiendases;
    }

    public void setTiendases(Set<Tienda> tiendas) {
        if (this.tiendases != null) {
            this.tiendases.forEach(i -> i.setCliente(null));
        }
        if (tiendas != null) {
            tiendas.forEach(i -> i.setCliente(this));
        }
        this.tiendases = tiendas;
    }

    public Cliente tiendases(Set<Tienda> tiendas) {
        this.setTiendases(tiendas);
        return this;
    }

    public Cliente addTiendas(Tienda tienda) {
        this.tiendases.add(tienda);
        tienda.setCliente(this);
        return this;
    }

    public Cliente removeTiendas(Tienda tienda) {
        this.tiendases.remove(tienda);
        tienda.setCliente(null);
        return this;
    }

    public Set<Pedido> getPedidoses() {
        return this.pedidoses;
    }

    public void setPedidoses(Set<Pedido> pedidos) {
        if (this.pedidoses != null) {
            this.pedidoses.forEach(i -> i.setCliente(null));
        }
        if (pedidos != null) {
            pedidos.forEach(i -> i.setCliente(this));
        }
        this.pedidoses = pedidos;
    }

    public Cliente pedidoses(Set<Pedido> pedidos) {
        this.setPedidoses(pedidos);
        return this;
    }

    public Cliente addPedidos(Pedido pedido) {
        this.pedidoses.add(pedido);
        pedido.setCliente(this);
        return this;
    }

    public Cliente removePedidos(Pedido pedido) {
        this.pedidoses.remove(pedido);
        pedido.setCliente(null);
        return this;
    }

    public Repartidor getRepartidor() {
        return this.repartidor;
    }

    public void setRepartidor(Repartidor repartidor) {
        if (this.repartidor != null) {
            this.repartidor.setCliente(null);
        }
        if (repartidor != null) {
            repartidor.setCliente(this);
        }
        this.repartidor = repartidor;
    }

    public Cliente repartidor(Repartidor repartidor) {
        this.setRepartidor(repartidor);
        return this;
    }

    public Carrito getCarrito() {
        return this.carrito;
    }

    public void setCarrito(Carrito carrito) {
        if (this.carrito != null) {
            this.carrito.setCliente(null);
        }
        if (carrito != null) {
            carrito.setCliente(this);
        }
        this.carrito = carrito;
    }

    public Cliente carrito(Carrito carrito) {
        this.setCarrito(carrito);
        return this;
    }

    public TipoDocumento getTipoDocumento() {
        return this.tipoDocumento;
    }

    public void setTipoDocumento(TipoDocumento tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public Cliente tipoDocumento(TipoDocumento tipoDocumento) {
        this.setTipoDocumento(tipoDocumento);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Cliente)) {
            return false;
        }
        return getId() != null && getId().equals(((Cliente) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Cliente{" +
            "id=" + getId() +
            ", numeroDocumento='" + getNumeroDocumento() + "'" +
            ", nombres='" + getNombres() + "'" +
            ", apellidos='" + getApellidos() + "'" +
            ", telefono='" + getTelefono() + "'" +
            ", fotoPerfil='" + getFotoPerfil() + "'" +
            ", fotoPerfilContentType='" + getFotoPerfilContentType() + "'" +
            ", activo='" + getActivo() + "'" +
            "}";
    }
}
