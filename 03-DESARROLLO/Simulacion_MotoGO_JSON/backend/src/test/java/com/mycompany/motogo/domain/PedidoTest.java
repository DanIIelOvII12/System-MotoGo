package com.mycompany.motogo.domain;

import static com.mycompany.motogo.domain.CarritoDetalleTestSamples.*;
import static com.mycompany.motogo.domain.ClienteTestSamples.*;
import static com.mycompany.motogo.domain.DireccionTestSamples.*;
import static com.mycompany.motogo.domain.FacturaTestSamples.*;
import static com.mycompany.motogo.domain.PagoTestSamples.*;
import static com.mycompany.motogo.domain.PedidoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.motogo.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class PedidoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Pedido.class);
        Pedido pedido1 = getPedidoSample1();
        Pedido pedido2 = new Pedido();
        assertThat(pedido1).isNotEqualTo(pedido2);

        pedido2.setId(pedido1.getId());
        assertThat(pedido1).isEqualTo(pedido2);

        pedido2 = getPedidoSample2();
        assertThat(pedido1).isNotEqualTo(pedido2);
    }

    @Test
    void facturaTest() {
        Pedido pedido = getPedidoRandomSampleGenerator();
        Factura facturaBack = getFacturaRandomSampleGenerator();

        pedido.setFactura(facturaBack);
        assertThat(pedido.getFactura()).isEqualTo(facturaBack);
        assertThat(facturaBack.getPedido()).isEqualTo(pedido);

        pedido.factura(null);
        assertThat(pedido.getFactura()).isNull();
        assertThat(facturaBack.getPedido()).isNull();
    }

    @Test
    void pagoTest() {
        Pedido pedido = getPedidoRandomSampleGenerator();
        Pago pagoBack = getPagoRandomSampleGenerator();

        pedido.setPago(pagoBack);
        assertThat(pedido.getPago()).isEqualTo(pagoBack);
        assertThat(pagoBack.getPedido()).isEqualTo(pedido);

        pedido.pago(null);
        assertThat(pedido.getPago()).isNull();
        assertThat(pagoBack.getPedido()).isNull();
    }

    @Test
    void clienteTest() {
        Pedido pedido = getPedidoRandomSampleGenerator();
        Cliente clienteBack = getClienteRandomSampleGenerator();

        pedido.setCliente(clienteBack);
        assertThat(pedido.getCliente()).isEqualTo(clienteBack);

        pedido.cliente(null);
        assertThat(pedido.getCliente()).isNull();
    }

    @Test
    void direccionTest() {
        Pedido pedido = getPedidoRandomSampleGenerator();
        Direccion direccionBack = getDireccionRandomSampleGenerator();

        pedido.setDireccion(direccionBack);
        assertThat(pedido.getDireccion()).isEqualTo(direccionBack);

        pedido.direccion(null);
        assertThat(pedido.getDireccion()).isNull();
    }

    @Test
    void carritoDetalleTest() {
        Pedido pedido = getPedidoRandomSampleGenerator();
        CarritoDetalle carritoDetalleBack = getCarritoDetalleRandomSampleGenerator();

        pedido.setCarritoDetalle(carritoDetalleBack);
        assertThat(pedido.getCarritoDetalle()).isEqualTo(carritoDetalleBack);

        pedido.carritoDetalle(null);
        assertThat(pedido.getCarritoDetalle()).isNull();
    }
}
