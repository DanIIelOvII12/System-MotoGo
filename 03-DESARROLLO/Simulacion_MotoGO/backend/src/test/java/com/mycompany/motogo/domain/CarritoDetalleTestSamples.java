package com.mycompany.motogo.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class CarritoDetalleTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static CarritoDetalle getCarritoDetalleSample1() {
        return new CarritoDetalle().id(1L).cantidad(1);
    }

    public static CarritoDetalle getCarritoDetalleSample2() {
        return new CarritoDetalle().id(2L).cantidad(2);
    }

    public static CarritoDetalle getCarritoDetalleRandomSampleGenerator() {
        return new CarritoDetalle().id(longCount.incrementAndGet()).cantidad(intCount.incrementAndGet());
    }
}
