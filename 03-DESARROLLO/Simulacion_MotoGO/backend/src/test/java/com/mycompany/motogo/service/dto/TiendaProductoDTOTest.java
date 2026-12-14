package com.mycompany.motogo.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.motogo.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TiendaProductoDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(TiendaProductoDTO.class);
        TiendaProductoDTO tiendaProductoDTO1 = new TiendaProductoDTO();
        tiendaProductoDTO1.setId(1L);
        TiendaProductoDTO tiendaProductoDTO2 = new TiendaProductoDTO();
        assertThat(tiendaProductoDTO1).isNotEqualTo(tiendaProductoDTO2);
        tiendaProductoDTO2.setId(tiendaProductoDTO1.getId());
        assertThat(tiendaProductoDTO1).isEqualTo(tiendaProductoDTO2);
        tiendaProductoDTO2.setId(2L);
        assertThat(tiendaProductoDTO1).isNotEqualTo(tiendaProductoDTO2);
        tiendaProductoDTO1.setId(null);
        assertThat(tiendaProductoDTO1).isNotEqualTo(tiendaProductoDTO2);
    }
}
