package com.mycompany.motogo.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class TiendaProductoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static TiendaProducto getTiendaProductoSample1() {
        return new TiendaProducto().id(1L).stock(1).garantiaDias(1);
    }

    public static TiendaProducto getTiendaProductoSample2() {
        return new TiendaProducto().id(2L).stock(2).garantiaDias(2);
    }

    public static TiendaProducto getTiendaProductoRandomSampleGenerator() {
        return new TiendaProducto()
            .id(longCount.incrementAndGet())
            .stock(intCount.incrementAndGet())
            .garantiaDias(intCount.incrementAndGet());
    }
}
