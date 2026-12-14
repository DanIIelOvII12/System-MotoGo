package com.mycompany.motogo.service.mapper;

import static com.mycompany.motogo.domain.CarritoDetalleAsserts.*;
import static com.mycompany.motogo.domain.CarritoDetalleTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CarritoDetalleMapperTest {

    private CarritoDetalleMapper carritoDetalleMapper;

    @BeforeEach
    void setUp() {
        carritoDetalleMapper = new CarritoDetalleMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getCarritoDetalleSample1();
        var actual = carritoDetalleMapper.toEntity(carritoDetalleMapper.toDto(expected));
        assertCarritoDetalleAllPropertiesEquals(expected, actual);
    }
}
