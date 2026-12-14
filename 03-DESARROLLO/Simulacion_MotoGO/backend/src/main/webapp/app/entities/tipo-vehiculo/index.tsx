import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import TipoVehiculo from './tipo-vehiculo';
import TipoVehiculoDeleteDialog from './tipo-vehiculo-delete-dialog';
import TipoVehiculoDetail from './tipo-vehiculo-detail';
import TipoVehiculoUpdate from './tipo-vehiculo-update';

const TipoVehiculoRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<TipoVehiculo />} />
    <Route path="new" element={<TipoVehiculoUpdate />} />
    <Route path=":id">
      <Route index element={<TipoVehiculoDetail />} />
      <Route path="edit" element={<TipoVehiculoUpdate />} />
      <Route path="delete" element={<TipoVehiculoDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default TipoVehiculoRoutes;
