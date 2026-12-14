import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import CarritoDetalle from './carrito-detalle';
import CarritoDetalleDeleteDialog from './carrito-detalle-delete-dialog';
import CarritoDetalleDetail from './carrito-detalle-detail';
import CarritoDetalleUpdate from './carrito-detalle-update';

const CarritoDetalleRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<CarritoDetalle />} />
    <Route path="new" element={<CarritoDetalleUpdate />} />
    <Route path=":id">
      <Route index element={<CarritoDetalleDetail />} />
      <Route path="edit" element={<CarritoDetalleUpdate />} />
      <Route path="delete" element={<CarritoDetalleDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default CarritoDetalleRoutes;
