package com.mycompany.motogo.domain;

import static com.mycompany.motogo.domain.CategoriaProductoTestSamples.*;
import static com.mycompany.motogo.domain.TiendaCategoriaTestSamples.*;
import static com.mycompany.motogo.domain.TiendaTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.motogo.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TiendaCategoriaTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TiendaCategoria.class);
        TiendaCategoria tiendaCategoria1 = getTiendaCategoriaSample1();
        TiendaCategoria tiendaCategoria2 = new TiendaCategoria();
        assertThat(tiendaCategoria1).isNotEqualTo(tiendaCategoria2);

        tiendaCategoria2.setId(tiendaCategoria1.getId());
        assertThat(tiendaCategoria1).isEqualTo(tiendaCategoria2);

        tiendaCategoria2 = getTiendaCategoriaSample2();
        assertThat(tiendaCategoria1).isNotEqualTo(tiendaCategoria2);
    }

    @Test
    void tiendaTest() {
        TiendaCategoria tiendaCategoria = getTiendaCategoriaRandomSampleGenerator();
        Tienda tiendaBack = getTiendaRandomSampleGenerator();

        tiendaCategoria.setTienda(tiendaBack);
        assertThat(tiendaCategoria.getTienda()).isEqualTo(tiendaBack);

        tiendaCategoria.tienda(null);
        assertThat(tiendaCategoria.getTienda()).isNull();
    }

    @Test
    void categoriaProductoTest() {
        TiendaCategoria tiendaCategoria = getTiendaCategoriaRandomSampleGenerator();
        CategoriaProducto categoriaProductoBack = getCategoriaProductoRandomSampleGenerator();

        tiendaCategoria.setCategoriaProducto(categoriaProductoBack);
        assertThat(tiendaCategoria.getCategoriaProducto()).isEqualTo(categoriaProductoBack);

        tiendaCategoria.categoriaProducto(null);
        assertThat(tiendaCategoria.getCategoriaProducto()).isNull();
    }
}
