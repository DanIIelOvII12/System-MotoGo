package com.mycompany.motogo.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.motogo.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class CategoriaEspecificaDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(CategoriaEspecificaDTO.class);
        CategoriaEspecificaDTO categoriaEspecificaDTO1 = new CategoriaEspecificaDTO();
        categoriaEspecificaDTO1.setId(1L);
        CategoriaEspecificaDTO categoriaEspecificaDTO2 = new CategoriaEspecificaDTO();
        assertThat(categoriaEspecificaDTO1).isNotEqualTo(categoriaEspecificaDTO2);
        categoriaEspecificaDTO2.setId(categoriaEspecificaDTO1.getId());
        assertThat(categoriaEspecificaDTO1).isEqualTo(categoriaEspecificaDTO2);
        categoriaEspecificaDTO2.setId(2L);
        assertThat(categoriaEspecificaDTO1).isNotEqualTo(categoriaEspecificaDTO2);
        categoriaEspecificaDTO1.setId(null);
        assertThat(categoriaEspecificaDTO1).isNotEqualTo(categoriaEspecificaDTO2);
    }
}
