import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import Repartidor from './repartidor';
import RepartidorDeleteDialog from './repartidor-delete-dialog';
import RepartidorDetail from './repartidor-detail';
import RepartidorUpdate from './repartidor-update';

const RepartidorRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<Repartidor />} />
    <Route path="new" element={<RepartidorUpdate />} />
    <Route path=":id">
      <Route index element={<RepartidorDetail />} />
      <Route path="edit" element={<RepartidorUpdate />} />
      <Route path="delete" element={<RepartidorDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default RepartidorRoutes;
