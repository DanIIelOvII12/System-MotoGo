package com.mycompany.motogo.domain;

import static com.mycompany.motogo.domain.MetodoPagoTestSamples.*;
import static com.mycompany.motogo.domain.PagoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.motogo.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class MetodoPagoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MetodoPago.class);
        MetodoPago metodoPago1 = getMetodoPagoSample1();
        MetodoPago metodoPago2 = new MetodoPago();
        assertThat(metodoPago1).isNotEqualTo(metodoPago2);

        metodoPago2.setId(metodoPago1.getId());
        assertThat(metodoPago1).isEqualTo(metodoPago2);

        metodoPago2 = getMetodoPagoSample2();
        assertThat(metodoPago1).isNotEqualTo(metodoPago2);
    }

    @Test
    void pagosTest() {
        MetodoPago metodoPago = getMetodoPagoRandomSampleGenerator();
        Pago pagoBack = getPagoRandomSampleGenerator();

        metodoPago.addPagos(pagoBack);
        assertThat(metodoPago.getPagoses()).containsOnly(pagoBack);
        assertThat(pagoBack.getMetodoPago()).isEqualTo(metodoPago);

        metodoPago.removePagos(pagoBack);
        assertThat(metodoPago.getPagoses()).doesNotContain(pagoBack);
        assertThat(pagoBack.getMetodoPago()).isNull();

        metodoPago.pagoses(new HashSet<>(Set.of(pagoBack)));
        assertThat(metodoPago.getPagoses()).containsOnly(pagoBack);
        assertThat(pagoBack.getMetodoPago()).isEqualTo(metodoPago);

        metodoPago.setPagoses(new HashSet<>());
        assertThat(metodoPago.getPagoses()).doesNotContain(pagoBack);
        assertThat(pagoBack.getMetodoPago()).isNull();
    }
}
