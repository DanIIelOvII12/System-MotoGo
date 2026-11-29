package com.mycompany.motogo.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.motogo.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class CarritoDetalleDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(CarritoDetalleDTO.class);
        CarritoDetalleDTO carritoDetalleDTO1 = new CarritoDetalleDTO();
        carritoDetalleDTO1.setId(1L);
        CarritoDetalleDTO carritoDetalleDTO2 = new CarritoDetalleDTO();
        assertThat(carritoDetalleDTO1).isNotEqualTo(carritoDetalleDTO2);
        carritoDetalleDTO2.setId(carritoDetalleDTO1.getId());
        assertThat(carritoDetalleDTO1).isEqualTo(carritoDetalleDTO2);
        carritoDetalleDTO2.setId(2L);
        assertThat(carritoDetalleDTO1).isNotEqualTo(carritoDetalleDTO2);
        carritoDetalleDTO1.setId(null);
        assertThat(carritoDetalleDTO1).isNotEqualTo(carritoDetalleDTO2);
    }
}
