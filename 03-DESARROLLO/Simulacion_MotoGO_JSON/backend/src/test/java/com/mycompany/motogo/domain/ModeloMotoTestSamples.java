package com.mycompany.motogo.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class ModeloMotoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static ModeloMoto getModeloMotoSample1() {
        return new ModeloMoto().id(1L).nombreModelo("nombreModelo1").cilindraje(1);
    }

    public static ModeloMoto getModeloMotoSample2() {
        return new ModeloMoto().id(2L).nombreModelo("nombreModelo2").cilindraje(2);
    }

    public static ModeloMoto getModeloMotoRandomSampleGenerator() {
        return new ModeloMoto()
            .id(longCount.incrementAndGet())
            .nombreModelo(UUID.randomUUID().toString())
            .cilindraje(intCount.incrementAndGet());
    }
}
