package com.mycompany.motogo.domain;

import static com.mycompany.motogo.domain.CarritoDetalleTestSamples.*;
import static com.mycompany.motogo.domain.ProductoTestSamples.*;
import static com.mycompany.motogo.domain.TiendaProductoTestSamples.*;
import static com.mycompany.motogo.domain.TiendaTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.motogo.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class TiendaProductoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TiendaProducto.class);
        TiendaProducto tiendaProducto1 = getTiendaProductoSample1();
        TiendaProducto tiendaProducto2 = new TiendaProducto();
        assertThat(tiendaProducto1).isNotEqualTo(tiendaProducto2);

        tiendaProducto2.setId(tiendaProducto1.getId());
        assertThat(tiendaProducto1).isEqualTo(tiendaProducto2);

        tiendaProducto2 = getTiendaProductoSample2();
        assertThat(tiendaProducto1).isNotEqualTo(tiendaProducto2);
    }

    @Test
    void carritoDetallesTest() {
        TiendaProducto tiendaProducto = getTiendaProductoRandomSampleGenerator();
        CarritoDetalle carritoDetalleBack = getCarritoDetalleRandomSampleGenerator();

        tiendaProducto.addCarritoDetalles(carritoDetalleBack);
        assertThat(tiendaProducto.getCarritoDetalleses()).containsOnly(carritoDetalleBack);
        assertThat(carritoDetalleBack.getTiendaProducto()).isEqualTo(tiendaProducto);

        tiendaProducto.removeCarritoDetalles(carritoDetalleBack);
        assertThat(tiendaProducto.getCarritoDetalleses()).doesNotContain(carritoDetalleBack);
        assertThat(carritoDetalleBack.getTiendaProducto()).isNull();

        tiendaProducto.carritoDetalleses(new HashSet<>(Set.of(carritoDetalleBack)));
        assertThat(tiendaProducto.getCarritoDetalleses()).containsOnly(carritoDetalleBack);
        assertThat(carritoDetalleBack.getTiendaProducto()).isEqualTo(tiendaProducto);

        tiendaProducto.setCarritoDetalleses(new HashSet<>());
        assertThat(tiendaProducto.getCarritoDetalleses()).doesNotContain(carritoDetalleBack);
        assertThat(carritoDetalleBack.getTiendaProducto()).isNull();
    }

    @Test
    void tiendaTest() {
        TiendaProducto tiendaProducto = getTiendaProductoRandomSampleGenerator();
        Tienda tiendaBack = getTiendaRandomSampleGenerator();

        tiendaProducto.setTienda(tiendaBack);
        assertThat(tiendaProducto.getTienda()).isEqualTo(tiendaBack);

        tiendaProducto.tienda(null);
        assertThat(tiendaProducto.getTienda()).isNull();
    }

    @Test
    void productoTest() {
        TiendaProducto tiendaProducto = getTiendaProductoRandomSampleGenerator();
        Producto productoBack = getProductoRandomSampleGenerator();

        tiendaProducto.setProducto(productoBack);
        assertThat(tiendaProducto.getProducto()).isEqualTo(productoBack);

        tiendaProducto.producto(null);
        assertThat(tiendaProducto.getProducto()).isNull();
    }
}
