package com.mycompany.motogo.service.mapper;

import static com.mycompany.motogo.domain.MetodoPagoAsserts.*;
import static com.mycompany.motogo.domain.MetodoPagoTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MetodoPagoMapperTest {

    private MetodoPagoMapper metodoPagoMapper;

    @BeforeEach
    void setUp() {
        metodoPagoMapper = new MetodoPagoMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getMetodoPagoSample1();
        var actual = metodoPagoMapper.toEntity(metodoPagoMapper.toDto(expected));
        assertMetodoPagoAllPropertiesEquals(expected, actual);
    }
}
