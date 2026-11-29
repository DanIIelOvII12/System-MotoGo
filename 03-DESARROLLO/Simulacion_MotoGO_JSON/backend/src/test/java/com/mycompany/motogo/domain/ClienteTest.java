package com.mycompany.motogo.domain;

import static com.mycompany.motogo.domain.CarritoTestSamples.*;
import static com.mycompany.motogo.domain.ClienteTestSamples.*;
import static com.mycompany.motogo.domain.DireccionTestSamples.*;
import static com.mycompany.motogo.domain.PedidoTestSamples.*;
import static com.mycompany.motogo.domain.RepartidorTestSamples.*;
import static com.mycompany.motogo.domain.TiendaTestSamples.*;
import static com.mycompany.motogo.domain.TipoDocumentoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.motogo.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ClienteTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Cliente.class);
        Cliente cliente1 = getClienteSample1();
        Cliente cliente2 = new Cliente();
        assertThat(cliente1).isNotEqualTo(cliente2);

        cliente2.setId(cliente1.getId());
        assertThat(cliente1).isEqualTo(cliente2);

        cliente2 = getClienteSample2();
        assertThat(cliente1).isNotEqualTo(cliente2);
    }

    @Test
    void direccionesTest() {
        Cliente cliente = getClienteRandomSampleGenerator();
        Direccion direccionBack = getDireccionRandomSampleGenerator();

        cliente.addDirecciones(direccionBack);
        assertThat(cliente.getDireccioneses()).containsOnly(direccionBack);
        assertThat(direccionBack.getCliente()).isEqualTo(cliente);

        cliente.removeDirecciones(direccionBack);
        assertThat(cliente.getDireccioneses()).doesNotContain(direccionBack);
        assertThat(direccionBack.getCliente()).isNull();

        cliente.direccioneses(new HashSet<>(Set.of(direccionBack)));
        assertThat(cliente.getDireccioneses()).containsOnly(direccionBack);
        assertThat(direccionBack.getCliente()).isEqualTo(cliente);

        cliente.setDireccioneses(new HashSet<>());
        assertThat(cliente.getDireccioneses()).doesNotContain(direccionBack);
        assertThat(direccionBack.getCliente()).isNull();
    }

    @Test
    void tiendasTest() {
        Cliente cliente = getClienteRandomSampleGenerator();
        Tienda tiendaBack = getTiendaRandomSampleGenerator();

        cliente.addTiendas(tiendaBack);
        assertThat(cliente.getTiendases()).containsOnly(tiendaBack);
        assertThat(tiendaBack.getCliente()).isEqualTo(cliente);

        cliente.removeTiendas(tiendaBack);
        assertThat(cliente.getTiendases()).doesNotContain(tiendaBack);
        assertThat(tiendaBack.getCliente()).isNull();

        cliente.tiendases(new HashSet<>(Set.of(tiendaBack)));
        assertThat(cliente.getTiendases()).containsOnly(tiendaBack);
        assertThat(tiendaBack.getCliente()).isEqualTo(cliente);

        cliente.setTiendases(new HashSet<>());
        assertThat(cliente.getTiendases()).doesNotContain(tiendaBack);
        assertThat(tiendaBack.getCliente()).isNull();
    }

    @Test
    void pedidosTest() {
        Cliente cliente = getClienteRandomSampleGenerator();
        Pedido pedidoBack = getPedidoRandomSampleGenerator();

        cliente.addPedidos(pedidoBack);
        assertThat(cliente.getPedidoses()).containsOnly(pedidoBack);
        assertThat(pedidoBack.getCliente()).isEqualTo(cliente);

        cliente.removePedidos(pedidoBack);
        assertThat(cliente.getPedidoses()).doesNotContain(pedidoBack);
        assertThat(pedidoBack.getCliente()).isNull();

        cliente.pedidoses(new HashSet<>(Set.of(pedidoBack)));
        assertThat(cliente.getPedidoses()).containsOnly(pedidoBack);
        assertThat(pedidoBack.getCliente()).isEqualTo(cliente);

        cliente.setPedidoses(new HashSet<>());
        assertThat(cliente.getPedidoses()).doesNotContain(pedidoBack);
        assertThat(pedidoBack.getCliente()).isNull();
    }

    @Test
    void repartidorTest() {
        Cliente cliente = getClienteRandomSampleGenerator();
        Repartidor repartidorBack = getRepartidorRandomSampleGenerator();

        cliente.setRepartidor(repartidorBack);
        assertThat(cliente.getRepartidor()).isEqualTo(repartidorBack);
        assertThat(repartidorBack.getCliente()).isEqualTo(cliente);

        cliente.repartidor(null);
        assertThat(cliente.getRepartidor()).isNull();
        assertThat(repartidorBack.getCliente()).isNull();
    }

    @Test
    void carritoTest() {
        Cliente cliente = getClienteRandomSampleGenerator();
        Carrito carritoBack = getCarritoRandomSampleGenerator();

        cliente.setCarrito(carritoBack);
        assertThat(cliente.getCarrito()).isEqualTo(carritoBack);
        assertThat(carritoBack.getCliente()).isEqualTo(cliente);

        cliente.carrito(null);
        assertThat(cliente.getCarrito()).isNull();
        assertThat(carritoBack.getCliente()).isNull();
    }

    @Test
    void tipoDocumentoTest() {
        Cliente cliente = getClienteRandomSampleGenerator();
        TipoDocumento tipoDocumentoBack = getTipoDocumentoRandomSampleGenerator();

        cliente.setTipoDocumento(tipoDocumentoBack);
        assertThat(cliente.getTipoDocumento()).isEqualTo(tipoDocumentoBack);

        cliente.tipoDocumento(null);
        assertThat(cliente.getTipoDocumento()).isNull();
    }
}
