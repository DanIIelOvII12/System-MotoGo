package com.mycompany.motogo.domain;

import static com.mycompany.motogo.domain.CategoriaEspecificaTestSamples.*;
import static com.mycompany.motogo.domain.CategoriaProductoTestSamples.*;
import static com.mycompany.motogo.domain.ProductoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.motogo.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class CategoriaEspecificaTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(CategoriaEspecifica.class);
        CategoriaEspecifica categoriaEspecifica1 = getCategoriaEspecificaSample1();
        CategoriaEspecifica categoriaEspecifica2 = new CategoriaEspecifica();
        assertThat(categoriaEspecifica1).isNotEqualTo(categoriaEspecifica2);

        categoriaEspecifica2.setId(categoriaEspecifica1.getId());
        assertThat(categoriaEspecifica1).isEqualTo(categoriaEspecifica2);

        categoriaEspecifica2 = getCategoriaEspecificaSample2();
        assertThat(categoriaEspecifica1).isNotEqualTo(categoriaEspecifica2);
    }

    @Test
    void productosTest() {
        CategoriaEspecifica categoriaEspecifica = getCategoriaEspecificaRandomSampleGenerator();
        Producto productoBack = getProductoRandomSampleGenerator();

        categoriaEspecifica.addProductos(productoBack);
        assertThat(categoriaEspecifica.getProductoses()).containsOnly(productoBack);
        assertThat(productoBack.getCategoriaEspecifica()).isEqualTo(categoriaEspecifica);

        categoriaEspecifica.removeProductos(productoBack);
        assertThat(categoriaEspecifica.getProductoses()).doesNotContain(productoBack);
        assertThat(productoBack.getCategoriaEspecifica()).isNull();

        categoriaEspecifica.productoses(new HashSet<>(Set.of(productoBack)));
        assertThat(categoriaEspecifica.getProductoses()).containsOnly(productoBack);
        assertThat(productoBack.getCategoriaEspecifica()).isEqualTo(categoriaEspecifica);

        categoriaEspecifica.setProductoses(new HashSet<>());
        assertThat(categoriaEspecifica.getProductoses()).doesNotContain(productoBack);
        assertThat(productoBack.getCategoriaEspecifica()).isNull();
    }

    @Test
    void categoriaProductoTest() {
        CategoriaEspecifica categoriaEspecifica = getCategoriaEspecificaRandomSampleGenerator();
        CategoriaProducto categoriaProductoBack = getCategoriaProductoRandomSampleGenerator();

        categoriaEspecifica.setCategoriaProducto(categoriaProductoBack);
        assertThat(categoriaEspecifica.getCategoriaProducto()).isEqualTo(categoriaProductoBack);

        categoriaEspecifica.categoriaProducto(null);
        assertThat(categoriaEspecifica.getCategoriaProducto()).isNull();
    }
}
