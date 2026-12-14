package com.mycompany.motogo.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.motogo.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TiendaCategoriaDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(TiendaCategoriaDTO.class);
        TiendaCategoriaDTO tiendaCategoriaDTO1 = new TiendaCategoriaDTO();
        tiendaCategoriaDTO1.setId(1L);
        TiendaCategoriaDTO tiendaCategoriaDTO2 = new TiendaCategoriaDTO();
        assertThat(tiendaCategoriaDTO1).isNotEqualTo(tiendaCategoriaDTO2);
        tiendaCategoriaDTO2.setId(tiendaCategoriaDTO1.getId());
        assertThat(tiendaCategoriaDTO1).isEqualTo(tiendaCategoriaDTO2);
        tiendaCategoriaDTO2.setId(2L);
        assertThat(tiendaCategoriaDTO1).isNotEqualTo(tiendaCategoriaDTO2);
        tiendaCategoriaDTO1.setId(null);
        assertThat(tiendaCategoriaDTO1).isNotEqualTo(tiendaCategoriaDTO2);
    }
}
