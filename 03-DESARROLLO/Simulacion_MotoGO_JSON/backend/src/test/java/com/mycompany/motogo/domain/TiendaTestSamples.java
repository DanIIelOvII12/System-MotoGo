package com.mycompany.motogo.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class TiendaTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static Tienda getTiendaSample1() {
        return new Tienda()
            .id(1L)
            .nomTienda("nomTienda1")
            .nit("nit1")
            .descripcion("descripcion1")
            .telTienda("telTienda1")
            .correoTienda("correoTienda1")
            .direccionTienda("direccionTienda1")
            .ciudadTienda("ciudadTienda1")
            .departamentoTienda("departamentoTienda1");
    }

    public static Tienda getTiendaSample2() {
        return new Tienda()
            .id(2L)
            .nomTienda("nomTienda2")
            .nit("nit2")
            .descripcion("descripcion2")
            .telTienda("telTienda2")
            .correoTienda("correoTienda2")
            .direccionTienda("direccionTienda2")
            .ciudadTienda("ciudadTienda2")
            .departamentoTienda("departamentoTienda2");
    }

    public static Tienda getTiendaRandomSampleGenerator() {
        return new Tienda()
            .id(longCount.incrementAndGet())
            .nomTienda(UUID.randomUUID().toString())
            .nit(UUID.randomUUID().toString())
            .descripcion(UUID.randomUUID().toString())
            .telTienda(UUID.randomUUID().toString())
            .correoTienda(UUID.randomUUID().toString())
            .direccionTienda(UUID.randomUUID().toString())
            .ciudadTienda(UUID.randomUUID().toString())
            .departamentoTienda(UUID.randomUUID().toString());
    }
}
