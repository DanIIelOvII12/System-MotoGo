package com.mycompany.motogo.domain;

import static com.mycompany.motogo.domain.CiudadTestSamples.*;
import static com.mycompany.motogo.domain.DepartamentoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.motogo.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class DepartamentoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Departamento.class);
        Departamento departamento1 = getDepartamentoSample1();
        Departamento departamento2 = new Departamento();
        assertThat(departamento1).isNotEqualTo(departamento2);

        departamento2.setId(departamento1.getId());
        assertThat(departamento1).isEqualTo(departamento2);

        departamento2 = getDepartamentoSample2();
        assertThat(departamento1).isNotEqualTo(departamento2);
    }

    @Test
    void ciudadesTest() {
        Departamento departamento = getDepartamentoRandomSampleGenerator();
        Ciudad ciudadBack = getCiudadRandomSampleGenerator();

        departamento.addCiudades(ciudadBack);
        assertThat(departamento.getCiudadeses()).containsOnly(ciudadBack);
        assertThat(ciudadBack.getDepartamento()).isEqualTo(departamento);

        departamento.removeCiudades(ciudadBack);
        assertThat(departamento.getCiudadeses()).doesNotContain(ciudadBack);
        assertThat(ciudadBack.getDepartamento()).isNull();

        departamento.ciudadeses(new HashSet<>(Set.of(ciudadBack)));
        assertThat(departamento.getCiudadeses()).containsOnly(ciudadBack);
        assertThat(ciudadBack.getDepartamento()).isEqualTo(departamento);

        departamento.setCiudadeses(new HashSet<>());
        assertThat(departamento.getCiudadeses()).doesNotContain(ciudadBack);
        assertThat(ciudadBack.getDepartamento()).isNull();
    }
}
