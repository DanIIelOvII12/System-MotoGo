package com.mycompany.motogo.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class DireccionTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static Direccion getDireccionSample1() {
        return new Direccion()
            .id(1L)
            .tipoLugar("tipoLugar1")
            .direccion("direccion1")
            .barrio("barrio1")
            .codigoPostal("codigoPostal1")
            .info("info1");
    }

    public static Direccion getDireccionSample2() {
        return new Direccion()
            .id(2L)
            .tipoLugar("tipoLugar2")
            .direccion("direccion2")
            .barrio("barrio2")
            .codigoPostal("codigoPostal2")
            .info("info2");
    }

    public static Direccion getDireccionRandomSampleGenerator() {
        return new Direccion()
            .id(longCount.incrementAndGet())
            .tipoLugar(UUID.randomUUID().toString())
            .direccion(UUID.randomUUID().toString())
            .barrio(UUID.randomUUID().toString())
            .codigoPostal(UUID.randomUUID().toString())
            .info(UUID.randomUUID().toString());
    }
}
