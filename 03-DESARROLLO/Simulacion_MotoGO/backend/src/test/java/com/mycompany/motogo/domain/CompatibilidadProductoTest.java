package com.mycompany.motogo.domain;

import static com.mycompany.motogo.domain.CompatibilidadProductoTestSamples.*;
import static com.mycompany.motogo.domain.ModeloMotoTestSamples.*;
import static com.mycompany.motogo.domain.ProductoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.motogo.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class CompatibilidadProductoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(CompatibilidadProducto.class);
        CompatibilidadProducto compatibilidadProducto1 = getCompatibilidadProductoSample1();
        CompatibilidadProducto compatibilidadProducto2 = new CompatibilidadProducto();
        assertThat(compatibilidadProducto1).isNotEqualTo(compatibilidadProducto2);

        compatibilidadProducto2.setId(compatibilidadProducto1.getId());
        assertThat(compatibilidadProducto1).isEqualTo(compatibilidadProducto2);

        compatibilidadProducto2 = getCompatibilidadProductoSample2();
        assertThat(compatibilidadProducto1).isNotEqualTo(compatibilidadProducto2);
    }

    @Test
    void productoTest() {
        CompatibilidadProducto compatibilidadProducto = getCompatibilidadProductoRandomSampleGenerator();
        Producto productoBack = getProductoRandomSampleGenerator();

        compatibilidadProducto.setProducto(productoBack);
        assertThat(compatibilidadProducto.getProducto()).isEqualTo(productoBack);

        compatibilidadProducto.producto(null);
        assertThat(compatibilidadProducto.getProducto()).isNull();
    }

    @Test
    void modeloMotoTest() {
        CompatibilidadProducto compatibilidadProducto = getCompatibilidadProductoRandomSampleGenerator();
        ModeloMoto modeloMotoBack = getModeloMotoRandomSampleGenerator();

        compatibilidadProducto.setModeloMoto(modeloMotoBack);
        assertThat(compatibilidadProducto.getModeloMoto()).isEqualTo(modeloMotoBack);

        compatibilidadProducto.modeloMoto(null);
        assertThat(compatibilidadProducto.getModeloMoto()).isNull();
    }
}
