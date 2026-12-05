package com.mycompany.motogo.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class RepartidorTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static Repartidor getRepartidorSample1() {
        return new Repartidor().id(1L).numLicencia("numLicencia1").observacion("observacion1");
    }

    public static Repartidor getRepartidorSample2() {
        return new Repartidor().id(2L).numLicencia("numLicencia2").observacion("observacion2");
    }

    public static Repartidor getRepartidorRandomSampleGenerator() {
        return new Repartidor()
            .id(longCount.incrementAndGet())
            .numLicencia(UUID.randomUUID().toString())
            .observacion(UUID.randomUUID().toString());
    }
}
