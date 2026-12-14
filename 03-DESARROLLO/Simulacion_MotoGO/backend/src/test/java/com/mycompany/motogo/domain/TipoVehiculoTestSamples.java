package com.mycompany.motogo.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class TipoVehiculoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static TipoVehiculo getTipoVehiculoSample1() {
        return new TipoVehiculo().id(1L).nomVehiculo("nomVehiculo1");
    }

    public static TipoVehiculo getTipoVehiculoSample2() {
        return new TipoVehiculo().id(2L).nomVehiculo("nomVehiculo2");
    }

    public static TipoVehiculo getTipoVehiculoRandomSampleGenerator() {
        return new TipoVehiculo().id(longCount.incrementAndGet()).nomVehiculo(UUID.randomUUID().toString());
    }
}
