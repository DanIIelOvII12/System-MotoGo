package com.mycompany.motogo.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class CategoriaEspecificaTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static CategoriaEspecifica getCategoriaEspecificaSample1() {
        return new CategoriaEspecifica().id(1L).nombre("nombre1").descripcion("descripcion1");
    }

    public static CategoriaEspecifica getCategoriaEspecificaSample2() {
        return new CategoriaEspecifica().id(2L).nombre("nombre2").descripcion("descripcion2");
    }

    public static CategoriaEspecifica getCategoriaEspecificaRandomSampleGenerator() {
        return new CategoriaEspecifica()
            .id(longCount.incrementAndGet())
            .nombre(UUID.randomUUID().toString())
            .descripcion(UUID.randomUUID().toString());
    }
}
