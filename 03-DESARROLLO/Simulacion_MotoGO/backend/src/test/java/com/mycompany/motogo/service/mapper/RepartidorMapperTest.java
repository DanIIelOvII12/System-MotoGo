package com.mycompany.motogo.service.mapper;

import static com.mycompany.motogo.domain.RepartidorAsserts.*;
import static com.mycompany.motogo.domain.RepartidorTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RepartidorMapperTest {

    private RepartidorMapper repartidorMapper;

    @BeforeEach
    void setUp() {
        repartidorMapper = new RepartidorMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getRepartidorSample1();
        var actual = repartidorMapper.toEntity(repartidorMapper.toDto(expected));
        assertRepartidorAllPropertiesEquals(expected, actual);
    }
}
