package com.mycompany.motogo.domain;

import static com.mycompany.motogo.domain.RepartidorTestSamples.*;
import static com.mycompany.motogo.domain.TipoVehiculoTestSamples.*;
import static com.mycompany.motogo.domain.VehiculoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.motogo.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class VehiculoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Vehiculo.class);
        Vehiculo vehiculo1 = getVehiculoSample1();
        Vehiculo vehiculo2 = new Vehiculo();
        assertThat(vehiculo1).isNotEqualTo(vehiculo2);

        vehiculo2.setId(vehiculo1.getId());
        assertThat(vehiculo1).isEqualTo(vehiculo2);

        vehiculo2 = getVehiculoSample2();
        assertThat(vehiculo1).isNotEqualTo(vehiculo2);
    }

    @Test
    void repartidorTest() {
        Vehiculo vehiculo = getVehiculoRandomSampleGenerator();
        Repartidor repartidorBack = getRepartidorRandomSampleGenerator();

        vehiculo.setRepartidor(repartidorBack);
        assertThat(vehiculo.getRepartidor()).isEqualTo(repartidorBack);

        vehiculo.repartidor(null);
        assertThat(vehiculo.getRepartidor()).isNull();
    }

    @Test
    void tipoVehiculoTest() {
        Vehiculo vehiculo = getVehiculoRandomSampleGenerator();
        TipoVehiculo tipoVehiculoBack = getTipoVehiculoRandomSampleGenerator();

        vehiculo.setTipoVehiculo(tipoVehiculoBack);
        assertThat(vehiculo.getTipoVehiculo()).isEqualTo(tipoVehiculoBack);

        vehiculo.tipoVehiculo(null);
        assertThat(vehiculo.getTipoVehiculo()).isNull();
    }
}
