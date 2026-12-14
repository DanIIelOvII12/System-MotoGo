package com.mycompany.motogo.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class MarcaMotoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static MarcaMoto getMarcaMotoSample1() {
        return new MarcaMoto().id(1L).nombre("nombre1");
    }

    public static MarcaMoto getMarcaMotoSample2() {
        return new MarcaMoto().id(2L).nombre("nombre2");
    }

    public static MarcaMoto getMarcaMotoRandomSampleGenerator() {
        return new MarcaMoto().id(longCount.incrementAndGet()).nombre(UUID.randomUUID().toString());
    }
}
