package com.mycompany.motogo.service.mapper;

import static com.mycompany.motogo.domain.ModeloMotoAsserts.*;
import static com.mycompany.motogo.domain.ModeloMotoTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ModeloMotoMapperTest {

    private ModeloMotoMapper modeloMotoMapper;

    @BeforeEach
    void setUp() {
        modeloMotoMapper = new ModeloMotoMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getModeloMotoSample1();
        var actual = modeloMotoMapper.toEntity(modeloMotoMapper.toDto(expected));
        assertModeloMotoAllPropertiesEquals(expected, actual);
    }
}
