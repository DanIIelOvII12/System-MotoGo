import React from 'react';

import MenuItem from 'app/shared/layout/menus/menu-item';

const EntitiesMenu = () => {
  return (
    <>
      {/* prettier-ignore */}
      <MenuItem icon="asterisk" to="/tipo-documento">
        Tipo Documento
      </MenuItem>
      <MenuItem icon="asterisk" to="/repartidor">
        Repartidor
      </MenuItem>
      <MenuItem icon="asterisk" to="/cliente">
        Cliente
      </MenuItem>
      <MenuItem icon="asterisk" to="/direccion">
        Direccion
      </MenuItem>
      <MenuItem icon="asterisk" to="/tienda">
        Tienda
      </MenuItem>
      <MenuItem icon="asterisk" to="/categoria-especifica">
        Categoria Especifica
      </MenuItem>
      <MenuItem icon="asterisk" to="/tienda-producto">
        Tienda Producto
      </MenuItem>
      <MenuItem icon="asterisk" to="/producto">
        Producto
      </MenuItem>
      <MenuItem icon="asterisk" to="/categoria-producto">
        Categoria Producto
      </MenuItem>
      <MenuItem icon="asterisk" to="/marca-moto">
        Marca Moto
      </MenuItem>
      <MenuItem icon="asterisk" to="/modelo-moto">
        Modelo Moto
      </MenuItem>
      <MenuItem icon="asterisk" to="/compatibilidad-producto">
        Compatibilidad Producto
      </MenuItem>
      <MenuItem icon="asterisk" to="/tienda-categoria">
        Tienda Categoria
      </MenuItem>
      <MenuItem icon="asterisk" to="/pedido">
        Pedido
      </MenuItem>
      <MenuItem icon="asterisk" to="/factura">
        Factura
      </MenuItem>
      <MenuItem icon="asterisk" to="/metodo-pago">
        Metodo Pago
      </MenuItem>
      <MenuItem icon="asterisk" to="/pago">
        Pago
      </MenuItem>
      <MenuItem icon="asterisk" to="/vehiculo">
        Vehiculo
      </MenuItem>
      <MenuItem icon="asterisk" to="/tipo-vehiculo">
        Tipo Vehiculo
      </MenuItem>
      <MenuItem icon="asterisk" to="/carrito">
        Carrito
      </MenuItem>
      <MenuItem icon="asterisk" to="/carrito-detalle">
        Carrito Detalle
      </MenuItem>
      <MenuItem icon="asterisk" to="/ciudad">
        Ciudad
      </MenuItem>
      <MenuItem icon="asterisk" to="/departamento">
        Departamento
      </MenuItem>
      {/* jhipster-needle-add-entity-to-menu - JHipster will add entities to the menu here */}
    </>
  );
};

export default EntitiesMenu;
