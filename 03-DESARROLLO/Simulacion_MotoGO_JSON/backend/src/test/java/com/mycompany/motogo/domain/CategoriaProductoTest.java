package com.mycompany.motogo.domain;

import static com.mycompany.motogo.domain.CategoriaEspecificaTestSamples.*;
import static com.mycompany.motogo.domain.CategoriaProductoTestSamples.*;
import static com.mycompany.motogo.domain.TiendaCategoriaTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.motogo.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class CategoriaProductoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(CategoriaProducto.class);
        CategoriaProducto categoriaProducto1 = getCategoriaProductoSample1();
        CategoriaProducto categoriaProducto2 = new CategoriaProducto();
        assertThat(categoriaProducto1).isNotEqualTo(categoriaProducto2);

        categoriaProducto2.setId(categoriaProducto1.getId());
        assertThat(categoriaProducto1).isEqualTo(categoriaProducto2);

        categoriaProducto2 = getCategoriaProductoSample2();
        assertThat(categoriaProducto1).isNotEqualTo(categoriaProducto2);
    }

    @Test
    void tiendaCategoriasTest() {
        CategoriaProducto categoriaProducto = getCategoriaProductoRandomSampleGenerator();
        TiendaCategoria tiendaCategoriaBack = getTiendaCategoriaRandomSampleGenerator();

        categoriaProducto.addTiendaCategorias(tiendaCategoriaBack);
        assertThat(categoriaProducto.getTiendaCategoriases()).containsOnly(tiendaCategoriaBack);
        assertThat(tiendaCategoriaBack.getCategoriaProducto()).isEqualTo(categoriaProducto);

        categoriaProducto.removeTiendaCategorias(tiendaCategoriaBack);
        assertThat(categoriaProducto.getTiendaCategoriases()).doesNotContain(tiendaCategoriaBack);
        assertThat(tiendaCategoriaBack.getCategoriaProducto()).isNull();

        categoriaProducto.tiendaCategoriases(new HashSet<>(Set.of(tiendaCategoriaBack)));
        assertThat(categoriaProducto.getTiendaCategoriases()).containsOnly(tiendaCategoriaBack);
        assertThat(tiendaCategoriaBack.getCategoriaProducto()).isEqualTo(categoriaProducto);

        categoriaProducto.setTiendaCategoriases(new HashSet<>());
        assertThat(categoriaProducto.getTiendaCategoriases()).doesNotContain(tiendaCategoriaBack);
        assertThat(tiendaCategoriaBack.getCategoriaProducto()).isNull();
    }

    @Test
    void categoriaEspecificasTest() {
        CategoriaProducto categoriaProducto = getCategoriaProductoRandomSampleGenerator();
        CategoriaEspecifica categoriaEspecificaBack = getCategoriaEspecificaRandomSampleGenerator();

        categoriaProducto.addCategoriaEspecificas(categoriaEspecificaBack);
        assertThat(categoriaProducto.getCategoriaEspecificases()).containsOnly(categoriaEspecificaBack);
        assertThat(categoriaEspecificaBack.getCategoriaProducto()).isEqualTo(categoriaProducto);

        categoriaProducto.removeCategoriaEspecificas(categoriaEspecificaBack);
        assertThat(categoriaProducto.getCategoriaEspecificases()).doesNotContain(categoriaEspecificaBack);
        assertThat(categoriaEspecificaBack.getCategoriaProducto()).isNull();

        categoriaProducto.categoriaEspecificases(new HashSet<>(Set.of(categoriaEspecificaBack)));
        assertThat(categoriaProducto.getCategoriaEspecificases()).containsOnly(categoriaEspecificaBack);
        assertThat(categoriaEspecificaBack.getCategoriaProducto()).isEqualTo(categoriaProducto);

        categoriaProducto.setCategoriaEspecificases(new HashSet<>());
        assertThat(categoriaProducto.getCategoriaEspecificases()).doesNotContain(categoriaEspecificaBack);
        assertThat(categoriaEspecificaBack.getCategoriaProducto()).isNull();
    }
}
