package com.mycompany.motogo.domain;

import static com.mycompany.motogo.domain.MarcaMotoTestSamples.*;
import static com.mycompany.motogo.domain.ModeloMotoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.motogo.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class MarcaMotoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MarcaMoto.class);
        MarcaMoto marcaMoto1 = getMarcaMotoSample1();
        MarcaMoto marcaMoto2 = new MarcaMoto();
        assertThat(marcaMoto1).isNotEqualTo(marcaMoto2);

        marcaMoto2.setId(marcaMoto1.getId());
        assertThat(marcaMoto1).isEqualTo(marcaMoto2);

        marcaMoto2 = getMarcaMotoSample2();
        assertThat(marcaMoto1).isNotEqualTo(marcaMoto2);
    }

    @Test
    void modeloMotosTest() {
        MarcaMoto marcaMoto = getMarcaMotoRandomSampleGenerator();
        ModeloMoto modeloMotoBack = getModeloMotoRandomSampleGenerator();

        marcaMoto.addModeloMotos(modeloMotoBack);
        assertThat(marcaMoto.getModeloMotoses()).containsOnly(modeloMotoBack);
        assertThat(modeloMotoBack.getMarcaMoto()).isEqualTo(marcaMoto);

        marcaMoto.removeModeloMotos(modeloMotoBack);
        assertThat(marcaMoto.getModeloMotoses()).doesNotContain(modeloMotoBack);
        assertThat(modeloMotoBack.getMarcaMoto()).isNull();

        marcaMoto.modeloMotoses(new HashSet<>(Set.of(modeloMotoBack)));
        assertThat(marcaMoto.getModeloMotoses()).containsOnly(modeloMotoBack);
        assertThat(modeloMotoBack.getMarcaMoto()).isEqualTo(marcaMoto);

        marcaMoto.setModeloMotoses(new HashSet<>());
        assertThat(marcaMoto.getModeloMotoses()).doesNotContain(modeloMotoBack);
        assertThat(modeloMotoBack.getMarcaMoto()).isNull();
    }
}
