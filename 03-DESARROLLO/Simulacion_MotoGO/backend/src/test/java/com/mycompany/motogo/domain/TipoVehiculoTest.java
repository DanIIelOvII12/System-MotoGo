package com.mycompany.motogo.domain;

import static com.mycompany.motogo.domain.TipoVehiculoTestSamples.*;
import static com.mycompany.motogo.domain.VehiculoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.motogo.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class TipoVehiculoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TipoVehiculo.class);
        TipoVehiculo tipoVehiculo1 = getTipoVehiculoSample1();
        TipoVehiculo tipoVehiculo2 = new TipoVehiculo();
        assertThat(tipoVehiculo1).isNotEqualTo(tipoVehiculo2);

        tipoVehiculo2.setId(tipoVehiculo1.getId());
        assertThat(tipoVehiculo1).isEqualTo(tipoVehiculo2);

        tipoVehiculo2 = getTipoVehiculoSample2();
        assertThat(tipoVehiculo1).isNotEqualTo(tipoVehiculo2);
    }

    @Test
    void vehiculosTest() {
        TipoVehiculo tipoVehiculo = getTipoVehiculoRandomSampleGenerator();
        Vehiculo vehiculoBack = getVehiculoRandomSampleGenerator();

        tipoVehiculo.addVehiculos(vehiculoBack);
        assertThat(tipoVehiculo.getVehiculoses()).containsOnly(vehiculoBack);
        assertThat(vehiculoBack.getTipoVehiculo()).isEqualTo(tipoVehiculo);

        tipoVehiculo.removeVehiculos(vehiculoBack);
        assertThat(tipoVehiculo.getVehiculoses()).doesNotContain(vehiculoBack);
        assertThat(vehiculoBack.getTipoVehiculo()).isNull();

        tipoVehiculo.vehiculoses(new HashSet<>(Set.of(vehiculoBack)));
        assertThat(tipoVehiculo.getVehiculoses()).containsOnly(vehiculoBack);
        assertThat(vehiculoBack.getTipoVehiculo()).isEqualTo(tipoVehiculo);

        tipoVehiculo.setVehiculoses(new HashSet<>());
        assertThat(tipoVehiculo.getVehiculoses()).doesNotContain(vehiculoBack);
        assertThat(vehiculoBack.getTipoVehiculo()).isNull();
    }
}
