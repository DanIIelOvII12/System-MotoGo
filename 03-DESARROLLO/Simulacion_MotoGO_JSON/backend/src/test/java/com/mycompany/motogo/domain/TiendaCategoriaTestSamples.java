package com.mycompany.motogo.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class TiendaCategoriaTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static TiendaCategoria getTiendaCategoriaSample1() {
        return new TiendaCategoria().id(1L);
    }

    public static TiendaCategoria getTiendaCategoriaSample2() {
        return new TiendaCategoria().id(2L);
    }

    public static TiendaCategoria getTiendaCategoriaRandomSampleGenerator() {
        return new TiendaCategoria().id(longCount.incrementAndGet());
    }
}
