import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';
import PageNotFound from 'app/shared/error/page-not-found';

import ModeloMoto from './modelo-moto';
import CompatibilidadProducto from './compatibilidad-producto';
import TiendaCategoria from './tienda-categoria';
import Pedido from './pedido';
import Factura from './factura';
import MetodoPago from './metodo-pago';
import Pago from './pago';
import Vehiculo from './vehiculo';
import TipoVehiculo from './tipo-vehiculo';
import Carrito from './carrito';
import CarritoDetalle from './carrito-detalle';
import CategoriaEspecifica from './categoria-especifica';
import CategoriaProducto from './categoria-producto';
import Ciudad from './ciudad';
import Cliente from './cliente';
import Departamento from './departamento';
import Direccion from './direccion';
import MarcaMoto from './marca-moto';
import Producto from './producto';
import Repartidor from './repartidor';
import Tienda from './tienda';
import TiendaProducto from './tienda-producto';
import TipoDocumento from './tipo-documento';
/* jhipster-needle-add-route-import - JHipster will add routes here */

export default () => {
  return (
    <div>
      <ErrorBoundaryRoutes>
        {/* prettier-ignore */}
        <Route path="/tipo-documento/*" element={<TipoDocumento />} />
        <Route path="/repartidor/*" element={<Repartidor />} />
        <Route path="/cliente/*" element={<Cliente />} />
        <Route path="/direccion/*" element={<Direccion />} />
        <Route path="/tienda/*" element={<Tienda />} />
        <Route path="/categoria-especifica/*" element={<CategoriaEspecifica />} />
        <Route path="/tienda-producto/*" element={<TiendaProducto />} />
        <Route path="/producto/*" element={<Producto />} />
        <Route path="/categoria-producto/*" element={<CategoriaProducto />} />
        <Route path="/marca-moto/*" element={<MarcaMoto />} />
        <Route path="/modelo-moto/*" element={<ModeloMoto />} />
        <Route path="/compatibilidad-producto/*" element={<CompatibilidadProducto />} />
        <Route path="/tienda-categoria/*" element={<TiendaCategoria />} />
        <Route path="/pedido/*" element={<Pedido />} />
        <Route path="/factura/*" element={<Factura />} />
        <Route path="/metodo-pago/*" element={<MetodoPago />} />
        <Route path="/pago/*" element={<Pago />} />
        <Route path="/vehiculo/*" element={<Vehiculo />} />
        <Route path="/tipo-vehiculo/*" element={<TipoVehiculo />} />
        <Route path="/carrito/*" element={<Carrito />} />
        <Route path="/carrito-detalle/*" element={<CarritoDetalle />} />
        <Route path="/ciudad/*" element={<Ciudad />} />
        <Route path="/departamento/*" element={<Departamento />} />
        {/* jhipster-needle-add-route-path - JHipster will add routes here */}
        <Route path="*" element={<PageNotFound />} />
      </ErrorBoundaryRoutes>
    </div>
  );
};
