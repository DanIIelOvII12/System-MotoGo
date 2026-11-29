package com.mycompany.motogo.domain;

import static com.mycompany.motogo.domain.CategoriaEspecificaTestSamples.*;
import static com.mycompany.motogo.domain.CompatibilidadProductoTestSamples.*;
import static com.mycompany.motogo.domain.ProductoTestSamples.*;
import static com.mycompany.motogo.domain.TiendaProductoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.motogo.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ProductoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Producto.class);
        Producto producto1 = getProductoSample1();
        Producto producto2 = new Producto();
        assertThat(producto1).isNotEqualTo(producto2);

        producto2.setId(producto1.getId());
        assertThat(producto1).isEqualTo(producto2);

        producto2 = getProductoSample2();
        assertThat(producto1).isNotEqualTo(producto2);
    }

    @Test
    void compatibilidadProductosTest() {
        Producto producto = getProductoRandomSampleGenerator();
        CompatibilidadProducto compatibilidadProductoBack = getCompatibilidadProductoRandomSampleGenerator();

        producto.addCompatibilidadProductos(compatibilidadProductoBack);
        assertThat(producto.getCompatibilidadProductoses()).containsOnly(compatibilidadProductoBack);
        assertThat(compatibilidadProductoBack.getProducto()).isEqualTo(producto);

        producto.removeCompatibilidadProductos(compatibilidadProductoBack);
        assertThat(producto.getCompatibilidadProductoses()).doesNotContain(compatibilidadProductoBack);
        assertThat(compatibilidadProductoBack.getProducto()).isNull();

        producto.compatibilidadProductoses(new HashSet<>(Set.of(compatibilidadProductoBack)));
        assertThat(producto.getCompatibilidadProductoses()).containsOnly(compatibilidadProductoBack);
        assertThat(compatibilidadProductoBack.getProducto()).isEqualTo(producto);

        producto.setCompatibilidadProductoses(new HashSet<>());
        assertThat(producto.getCompatibilidadProductoses()).doesNotContain(compatibilidadProductoBack);
        assertThat(compatibilidadProductoBack.getProducto()).isNull();
    }

    @Test
    void tiendaProductosTest() {
        Producto producto = getProductoRandomSampleGenerator();
        TiendaProducto tiendaProductoBack = getTiendaProductoRandomSampleGenerator();

        producto.addTiendaProductos(tiendaProductoBack);
        assertThat(producto.getTiendaProductoses()).containsOnly(tiendaProductoBack);
        assertThat(tiendaProductoBack.getProducto()).isEqualTo(producto);

        producto.removeTiendaProductos(tiendaProductoBack);
        assertThat(producto.getTiendaProductoses()).doesNotContain(tiendaProductoBack);
        assertThat(tiendaProductoBack.getProducto()).isNull();

        producto.tiendaProductoses(new HashSet<>(Set.of(tiendaProductoBack)));
        assertThat(producto.getTiendaProductoses()).containsOnly(tiendaProductoBack);
        assertThat(tiendaProductoBack.getProducto()).isEqualTo(producto);

        producto.setTiendaProductoses(new HashSet<>());
        assertThat(producto.getTiendaProductoses()).doesNotContain(tiendaProductoBack);
        assertThat(tiendaProductoBack.getProducto()).isNull();
    }

    @Test
    void categoriaEspecificaTest() {
        Producto producto = getProductoRandomSampleGenerator();
        CategoriaEspecifica categoriaEspecificaBack = getCategoriaEspecificaRandomSampleGenerator();

        producto.setCategoriaEspecifica(categoriaEspecificaBack);
        assertThat(producto.getCategoriaEspecifica()).isEqualTo(categoriaEspecificaBack);

        producto.categoriaEspecifica(null);
        assertThat(producto.getCategoriaEspecifica()).isNull();
    }
}
