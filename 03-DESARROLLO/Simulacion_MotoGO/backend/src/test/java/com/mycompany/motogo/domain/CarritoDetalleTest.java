package com.mycompany.motogo.domain;

import static com.mycompany.motogo.domain.CarritoDetalleTestSamples.*;
import static com.mycompany.motogo.domain.CarritoTestSamples.*;
import static com.mycompany.motogo.domain.PedidoTestSamples.*;
import static com.mycompany.motogo.domain.TiendaProductoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.motogo.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class CarritoDetalleTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(CarritoDetalle.class);
        CarritoDetalle carritoDetalle1 = getCarritoDetalleSample1();
        CarritoDetalle carritoDetalle2 = new CarritoDetalle();
        assertThat(carritoDetalle1).isNotEqualTo(carritoDetalle2);

        carritoDetalle2.setId(carritoDetalle1.getId());
        assertThat(carritoDetalle1).isEqualTo(carritoDetalle2);

        carritoDetalle2 = getCarritoDetalleSample2();
        assertThat(carritoDetalle1).isNotEqualTo(carritoDetalle2);
    }

    @Test
    void pedidosTest() {
        CarritoDetalle carritoDetalle = getCarritoDetalleRandomSampleGenerator();
        Pedido pedidoBack = getPedidoRandomSampleGenerator();

        carritoDetalle.addPedidos(pedidoBack);
        assertThat(carritoDetalle.getPedidoses()).containsOnly(pedidoBack);
        assertThat(pedidoBack.getCarritoDetalle()).isEqualTo(carritoDetalle);

        carritoDetalle.removePedidos(pedidoBack);
        assertThat(carritoDetalle.getPedidoses()).doesNotContain(pedidoBack);
        assertThat(pedidoBack.getCarritoDetalle()).isNull();

        carritoDetalle.pedidoses(new HashSet<>(Set.of(pedidoBack)));
        assertThat(carritoDetalle.getPedidoses()).containsOnly(pedidoBack);
        assertThat(pedidoBack.getCarritoDetalle()).isEqualTo(carritoDetalle);

        carritoDetalle.setPedidoses(new HashSet<>());
        assertThat(carritoDetalle.getPedidoses()).doesNotContain(pedidoBack);
        assertThat(pedidoBack.getCarritoDetalle()).isNull();
    }

    @Test
    void tiendaProductoTest() {
        CarritoDetalle carritoDetalle = getCarritoDetalleRandomSampleGenerator();
        TiendaProducto tiendaProductoBack = getTiendaProductoRandomSampleGenerator();

        carritoDetalle.setTiendaProducto(tiendaProductoBack);
        assertThat(carritoDetalle.getTiendaProducto()).isEqualTo(tiendaProductoBack);

        carritoDetalle.tiendaProducto(null);
        assertThat(carritoDetalle.getTiendaProducto()).isNull();
    }

    @Test
    void carritoTest() {
        CarritoDetalle carritoDetalle = getCarritoDetalleRandomSampleGenerator();
        Carrito carritoBack = getCarritoRandomSampleGenerator();

        carritoDetalle.setCarrito(carritoBack);
        assertThat(carritoDetalle.getCarrito()).isEqualTo(carritoBack);

        carritoDetalle.carrito(null);
        assertThat(carritoDetalle.getCarrito()).isNull();
    }
}
