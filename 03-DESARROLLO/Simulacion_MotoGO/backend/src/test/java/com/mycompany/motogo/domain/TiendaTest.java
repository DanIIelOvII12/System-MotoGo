package com.mycompany.motogo.domain;

import static com.mycompany.motogo.domain.ClienteTestSamples.*;
import static com.mycompany.motogo.domain.TiendaCategoriaTestSamples.*;
import static com.mycompany.motogo.domain.TiendaProductoTestSamples.*;
import static com.mycompany.motogo.domain.TiendaTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.motogo.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class TiendaTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Tienda.class);
        Tienda tienda1 = getTiendaSample1();
        Tienda tienda2 = new Tienda();
        assertThat(tienda1).isNotEqualTo(tienda2);

        tienda2.setId(tienda1.getId());
        assertThat(tienda1).isEqualTo(tienda2);

        tienda2 = getTiendaSample2();
        assertThat(tienda1).isNotEqualTo(tienda2);
    }

    @Test
    void tiendaProductosTest() {
        Tienda tienda = getTiendaRandomSampleGenerator();
        TiendaProducto tiendaProductoBack = getTiendaProductoRandomSampleGenerator();

        tienda.addTiendaProductos(tiendaProductoBack);
        assertThat(tienda.getTiendaProductoses()).containsOnly(tiendaProductoBack);
        assertThat(tiendaProductoBack.getTienda()).isEqualTo(tienda);

        tienda.removeTiendaProductos(tiendaProductoBack);
        assertThat(tienda.getTiendaProductoses()).doesNotContain(tiendaProductoBack);
        assertThat(tiendaProductoBack.getTienda()).isNull();

        tienda.tiendaProductoses(new HashSet<>(Set.of(tiendaProductoBack)));
        assertThat(tienda.getTiendaProductoses()).containsOnly(tiendaProductoBack);
        assertThat(tiendaProductoBack.getTienda()).isEqualTo(tienda);

        tienda.setTiendaProductoses(new HashSet<>());
        assertThat(tienda.getTiendaProductoses()).doesNotContain(tiendaProductoBack);
        assertThat(tiendaProductoBack.getTienda()).isNull();
    }

    @Test
    void tiendaCategoriasTest() {
        Tienda tienda = getTiendaRandomSampleGenerator();
        TiendaCategoria tiendaCategoriaBack = getTiendaCategoriaRandomSampleGenerator();

        tienda.addTiendaCategorias(tiendaCategoriaBack);
        assertThat(tienda.getTiendaCategoriases()).containsOnly(tiendaCategoriaBack);
        assertThat(tiendaCategoriaBack.getTienda()).isEqualTo(tienda);

        tienda.removeTiendaCategorias(tiendaCategoriaBack);
        assertThat(tienda.getTiendaCategoriases()).doesNotContain(tiendaCategoriaBack);
        assertThat(tiendaCategoriaBack.getTienda()).isNull();

        tienda.tiendaCategoriases(new HashSet<>(Set.of(tiendaCategoriaBack)));
        assertThat(tienda.getTiendaCategoriases()).containsOnly(tiendaCategoriaBack);
        assertThat(tiendaCategoriaBack.getTienda()).isEqualTo(tienda);

        tienda.setTiendaCategoriases(new HashSet<>());
        assertThat(tienda.getTiendaCategoriases()).doesNotContain(tiendaCategoriaBack);
        assertThat(tiendaCategoriaBack.getTienda()).isNull();
    }

    @Test
    void clienteTest() {
        Tienda tienda = getTiendaRandomSampleGenerator();
        Cliente clienteBack = getClienteRandomSampleGenerator();

        tienda.setCliente(clienteBack);
        assertThat(tienda.getCliente()).isEqualTo(clienteBack);

        tienda.cliente(null);
        assertThat(tienda.getCliente()).isNull();
    }
}
