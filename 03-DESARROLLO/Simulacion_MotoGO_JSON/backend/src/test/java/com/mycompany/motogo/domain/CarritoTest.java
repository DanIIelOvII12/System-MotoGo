package com.mycompany.motogo.domain;

import static com.mycompany.motogo.domain.CarritoDetalleTestSamples.*;
import static com.mycompany.motogo.domain.CarritoTestSamples.*;
import static com.mycompany.motogo.domain.ClienteTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.motogo.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class CarritoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Carrito.class);
        Carrito carrito1 = getCarritoSample1();
        Carrito carrito2 = new Carrito();
        assertThat(carrito1).isNotEqualTo(carrito2);

        carrito2.setId(carrito1.getId());
        assertThat(carrito1).isEqualTo(carrito2);

        carrito2 = getCarritoSample2();
        assertThat(carrito1).isNotEqualTo(carrito2);
    }

    @Test
    void clienteTest() {
        Carrito carrito = getCarritoRandomSampleGenerator();
        Cliente clienteBack = getClienteRandomSampleGenerator();

        carrito.setCliente(clienteBack);
        assertThat(carrito.getCliente()).isEqualTo(clienteBack);

        carrito.cliente(null);
        assertThat(carrito.getCliente()).isNull();
    }

    @Test
    void carritoDetallesTest() {
        Carrito carrito = getCarritoRandomSampleGenerator();
        CarritoDetalle carritoDetalleBack = getCarritoDetalleRandomSampleGenerator();

        carrito.addCarritoDetalles(carritoDetalleBack);
        assertThat(carrito.getCarritoDetalleses()).containsOnly(carritoDetalleBack);
        assertThat(carritoDetalleBack.getCarrito()).isEqualTo(carrito);

        carrito.removeCarritoDetalles(carritoDetalleBack);
        assertThat(carrito.getCarritoDetalleses()).doesNotContain(carritoDetalleBack);
        assertThat(carritoDetalleBack.getCarrito()).isNull();

        carrito.carritoDetalleses(new HashSet<>(Set.of(carritoDetalleBack)));
        assertThat(carrito.getCarritoDetalleses()).containsOnly(carritoDetalleBack);
        assertThat(carritoDetalleBack.getCarrito()).isEqualTo(carrito);

        carrito.setCarritoDetalleses(new HashSet<>());
        assertThat(carrito.getCarritoDetalleses()).doesNotContain(carritoDetalleBack);
        assertThat(carritoDetalleBack.getCarrito()).isNull();
    }
}
