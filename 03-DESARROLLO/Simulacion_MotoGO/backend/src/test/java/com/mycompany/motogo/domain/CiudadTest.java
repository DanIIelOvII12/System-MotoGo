package com.mycompany.motogo.domain;

import static com.mycompany.motogo.domain.CiudadTestSamples.*;
import static com.mycompany.motogo.domain.DepartamentoTestSamples.*;
import static com.mycompany.motogo.domain.DireccionTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.motogo.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class CiudadTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Ciudad.class);
        Ciudad ciudad1 = getCiudadSample1();
        Ciudad ciudad2 = new Ciudad();
        assertThat(ciudad1).isNotEqualTo(ciudad2);

        ciudad2.setId(ciudad1.getId());
        assertThat(ciudad1).isEqualTo(ciudad2);

        ciudad2 = getCiudadSample2();
        assertThat(ciudad1).isNotEqualTo(ciudad2);
    }

    @Test
    void direccionesTest() {
        Ciudad ciudad = getCiudadRandomSampleGenerator();
        Direccion direccionBack = getDireccionRandomSampleGenerator();

        ciudad.addDirecciones(direccionBack);
        assertThat(ciudad.getDireccioneses()).containsOnly(direccionBack);
        assertThat(direccionBack.getCiudad()).isEqualTo(ciudad);

        ciudad.removeDirecciones(direccionBack);
        assertThat(ciudad.getDireccioneses()).doesNotContain(direccionBack);
        assertThat(direccionBack.getCiudad()).isNull();

        ciudad.direccioneses(new HashSet<>(Set.of(direccionBack)));
        assertThat(ciudad.getDireccioneses()).containsOnly(direccionBack);
        assertThat(direccionBack.getCiudad()).isEqualTo(ciudad);

        ciudad.setDireccioneses(new HashSet<>());
        assertThat(ciudad.getDireccioneses()).doesNotContain(direccionBack);
        assertThat(direccionBack.getCiudad()).isNull();
    }

    @Test
    void departamentoTest() {
        Ciudad ciudad = getCiudadRandomSampleGenerator();
        Departamento departamentoBack = getDepartamentoRandomSampleGenerator();

        ciudad.setDepartamento(departamentoBack);
        assertThat(ciudad.getDepartamento()).isEqualTo(departamentoBack);

        ciudad.departamento(null);
        assertThat(ciudad.getDepartamento()).isNull();
    }
}
