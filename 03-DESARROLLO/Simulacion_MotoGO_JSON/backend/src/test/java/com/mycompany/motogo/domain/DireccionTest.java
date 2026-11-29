package com.mycompany.motogo.domain;

import static com.mycompany.motogo.domain.CiudadTestSamples.*;
import static com.mycompany.motogo.domain.ClienteTestSamples.*;
import static com.mycompany.motogo.domain.DireccionTestSamples.*;
import static com.mycompany.motogo.domain.PedidoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.motogo.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class DireccionTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Direccion.class);
        Direccion direccion1 = getDireccionSample1();
        Direccion direccion2 = new Direccion();
        assertThat(direccion1).isNotEqualTo(direccion2);

        direccion2.setId(direccion1.getId());
        assertThat(direccion1).isEqualTo(direccion2);

        direccion2 = getDireccionSample2();
        assertThat(direccion1).isNotEqualTo(direccion2);
    }

    @Test
    void pedidosTest() {
        Direccion direccion = getDireccionRandomSampleGenerator();
        Pedido pedidoBack = getPedidoRandomSampleGenerator();

        direccion.addPedidos(pedidoBack);
        assertThat(direccion.getPedidoses()).containsOnly(pedidoBack);
        assertThat(pedidoBack.getDireccion()).isEqualTo(direccion);

        direccion.removePedidos(pedidoBack);
        assertThat(direccion.getPedidoses()).doesNotContain(pedidoBack);
        assertThat(pedidoBack.getDireccion()).isNull();

        direccion.pedidoses(new HashSet<>(Set.of(pedidoBack)));
        assertThat(direccion.getPedidoses()).containsOnly(pedidoBack);
        assertThat(pedidoBack.getDireccion()).isEqualTo(direccion);

        direccion.setPedidoses(new HashSet<>());
        assertThat(direccion.getPedidoses()).doesNotContain(pedidoBack);
        assertThat(pedidoBack.getDireccion()).isNull();
    }

    @Test
    void clienteTest() {
        Direccion direccion = getDireccionRandomSampleGenerator();
        Cliente clienteBack = getClienteRandomSampleGenerator();

        direccion.setCliente(clienteBack);
        assertThat(direccion.getCliente()).isEqualTo(clienteBack);

        direccion.cliente(null);
        assertThat(direccion.getCliente()).isNull();
    }

    @Test
    void ciudadTest() {
        Direccion direccion = getDireccionRandomSampleGenerator();
        Ciudad ciudadBack = getCiudadRandomSampleGenerator();

        direccion.setCiudad(ciudadBack);
        assertThat(direccion.getCiudad()).isEqualTo(ciudadBack);

        direccion.ciudad(null);
        assertThat(direccion.getCiudad()).isNull();
    }
}
