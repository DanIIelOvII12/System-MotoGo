package com.mycompany.motogo.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ClienteTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static Cliente getClienteSample1() {
        return new Cliente().id(1L).numeroDocumento("numeroDocumento1").nombres("nombres1").apellidos("apellidos1").telefono("telefono1");
    }

    public static Cliente getClienteSample2() {
        return new Cliente().id(2L).numeroDocumento("numeroDocumento2").nombres("nombres2").apellidos("apellidos2").telefono("telefono2");
    }

    public static Cliente getClienteRandomSampleGenerator() {
        return new Cliente()
            .id(longCount.incrementAndGet())
            .numeroDocumento(UUID.randomUUID().toString())
            .nombres(UUID.randomUUID().toString())
            .apellidos(UUID.randomUUID().toString())
            .telefono(UUID.randomUUID().toString());
    }
}
