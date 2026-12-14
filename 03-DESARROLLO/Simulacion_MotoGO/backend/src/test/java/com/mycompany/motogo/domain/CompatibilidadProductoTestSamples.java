package com.mycompany.motogo.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class CompatibilidadProductoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static CompatibilidadProducto getCompatibilidadProductoSample1() {
        return new CompatibilidadProducto().id(1L);
    }

    public static CompatibilidadProducto getCompatibilidadProductoSample2() {
        return new CompatibilidadProducto().id(2L);
    }

    public static CompatibilidadProducto getCompatibilidadProductoRandomSampleGenerator() {
        return new CompatibilidadProducto().id(longCount.incrementAndGet());
    }
}
