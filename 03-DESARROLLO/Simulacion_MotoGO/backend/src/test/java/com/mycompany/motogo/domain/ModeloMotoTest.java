package com.mycompany.motogo.domain;

import static com.mycompany.motogo.domain.CompatibilidadProductoTestSamples.*;
import static com.mycompany.motogo.domain.MarcaMotoTestSamples.*;
import static com.mycompany.motogo.domain.ModeloMotoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.motogo.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ModeloMotoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ModeloMoto.class);
        ModeloMoto modeloMoto1 = getModeloMotoSample1();
        ModeloMoto modeloMoto2 = new ModeloMoto();
        assertThat(modeloMoto1).isNotEqualTo(modeloMoto2);

        modeloMoto2.setId(modeloMoto1.getId());
        assertThat(modeloMoto1).isEqualTo(modeloMoto2);

        modeloMoto2 = getModeloMotoSample2();
        assertThat(modeloMoto1).isNotEqualTo(modeloMoto2);
    }

    @Test
    void compatibilidadProductosTest() {
        ModeloMoto modeloMoto = getModeloMotoRandomSampleGenerator();
        CompatibilidadProducto compatibilidadProductoBack = getCompatibilidadProductoRandomSampleGenerator();

        modeloMoto.addCompatibilidadProductos(compatibilidadProductoBack);
        assertThat(modeloMoto.getCompatibilidadProductoses()).containsOnly(compatibilidadProductoBack);
        assertThat(compatibilidadProductoBack.getModeloMoto()).isEqualTo(modeloMoto);

        modeloMoto.removeCompatibilidadProductos(compatibilidadProductoBack);
        assertThat(modeloMoto.getCompatibilidadProductoses()).doesNotContain(compatibilidadProductoBack);
        assertThat(compatibilidadProductoBack.getModeloMoto()).isNull();

        modeloMoto.compatibilidadProductoses(new HashSet<>(Set.of(compatibilidadProductoBack)));
        assertThat(modeloMoto.getCompatibilidadProductoses()).containsOnly(compatibilidadProductoBack);
        assertThat(compatibilidadProductoBack.getModeloMoto()).isEqualTo(modeloMoto);

        modeloMoto.setCompatibilidadProductoses(new HashSet<>());
        assertThat(modeloMoto.getCompatibilidadProductoses()).doesNotContain(compatibilidadProductoBack);
        assertThat(compatibilidadProductoBack.getModeloMoto()).isNull();
    }

    @Test
    void marcaMotoTest() {
        ModeloMoto modeloMoto = getModeloMotoRandomSampleGenerator();
        MarcaMoto marcaMotoBack = getMarcaMotoRandomSampleGenerator();

        modeloMoto.setMarcaMoto(marcaMotoBack);
        assertThat(modeloMoto.getMarcaMoto()).isEqualTo(marcaMotoBack);

        modeloMoto.marcaMoto(null);
        assertThat(modeloMoto.getMarcaMoto()).isNull();
    }
}
