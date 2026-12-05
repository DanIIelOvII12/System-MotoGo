package com.mycompany.motogo.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class CarritoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static Carrito getCarritoSample1() {
        return new Carrito().id(1L);
    }

    public static Carrito getCarritoSample2() {
        return new Carrito().id(2L);
    }

    public static Carrito getCarritoRandomSampleGenerator() {
        return new Carrito().id(longCount.incrementAndGet());
    }
}
