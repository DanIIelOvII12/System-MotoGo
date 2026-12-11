import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import MetodoPago from './metodo-pago';
import MetodoPagoDeleteDialog from './metodo-pago-delete-dialog';
import MetodoPagoDetail from './metodo-pago-detail';
import MetodoPagoUpdate from './metodo-pago-update';

const MetodoPagoRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<MetodoPago />} />
    <Route path="new" element={<MetodoPagoUpdate />} />
    <Route path=":id">
      <Route index element={<MetodoPagoDetail />} />
      <Route path="edit" element={<MetodoPagoUpdate />} />
      <Route path="delete" element={<MetodoPagoDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default MetodoPagoRoutes;
