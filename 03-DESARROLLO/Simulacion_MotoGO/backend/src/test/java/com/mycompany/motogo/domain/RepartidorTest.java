package com.mycompany.motogo.domain;

import static com.mycompany.motogo.domain.ClienteTestSamples.*;
import static com.mycompany.motogo.domain.RepartidorTestSamples.*;
import static com.mycompany.motogo.domain.VehiculoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.motogo.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class RepartidorTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Repartidor.class);
        Repartidor repartidor1 = getRepartidorSample1();
        Repartidor repartidor2 = new Repartidor();
        assertThat(repartidor1).isNotEqualTo(repartidor2);

        repartidor2.setId(repartidor1.getId());
        assertThat(repartidor1).isEqualTo(repartidor2);

        repartidor2 = getRepartidorSample2();
        assertThat(repartidor1).isNotEqualTo(repartidor2);
    }

    @Test
    void clienteTest() {
        Repartidor repartidor = getRepartidorRandomSampleGenerator();
        Cliente clienteBack = getClienteRandomSampleGenerator();

        repartidor.setCliente(clienteBack);
        assertThat(repartidor.getCliente()).isEqualTo(clienteBack);

        repartidor.cliente(null);
        assertThat(repartidor.getCliente()).isNull();
    }

    @Test
    void vehiculosTest() {
        Repartidor repartidor = getRepartidorRandomSampleGenerator();
        Vehiculo vehiculoBack = getVehiculoRandomSampleGenerator();

        repartidor.addVehiculos(vehiculoBack);
        assertThat(repartidor.getVehiculoses()).containsOnly(vehiculoBack);
        assertThat(vehiculoBack.getRepartidor()).isEqualTo(repartidor);

        repartidor.removeVehiculos(vehiculoBack);
        assertThat(repartidor.getVehiculoses()).doesNotContain(vehiculoBack);
        assertThat(vehiculoBack.getRepartidor()).isNull();

        repartidor.vehiculoses(new HashSet<>(Set.of(vehiculoBack)));
        assertThat(repartidor.getVehiculoses()).containsOnly(vehiculoBack);
        assertThat(vehiculoBack.getRepartidor()).isEqualTo(repartidor);

        repartidor.setVehiculoses(new HashSet<>());
        assertThat(repartidor.getVehiculoses()).doesNotContain(vehiculoBack);
        assertThat(vehiculoBack.getRepartidor()).isNull();
    }
}
