package com.mycompany.motogo.service.mapper;

import static com.mycompany.motogo.domain.CategoriaEspecificaAsserts.*;
import static com.mycompany.motogo.domain.CategoriaEspecificaTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CategoriaEspecificaMapperTest {

    private CategoriaEspecificaMapper categoriaEspecificaMapper;

    @BeforeEach
    void setUp() {
        categoriaEspecificaMapper = new CategoriaEspecificaMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getCategoriaEspecificaSample1();
        var actual = categoriaEspecificaMapper.toEntity(categoriaEspecificaMapper.toDto(expected));
        assertCategoriaEspecificaAllPropertiesEquals(expected, actual);
    }
}
