import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import Tienda from './tienda';
import TiendaDeleteDialog from './tienda-delete-dialog';
import TiendaDetail from './tienda-detail';
import TiendaUpdate from './tienda-update';

const TiendaRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<Tienda />} />
    <Route path="new" element={<TiendaUpdate />} />
    <Route path=":id">
      <Route index element={<TiendaDetail />} />
      <Route path="edit" element={<TiendaUpdate />} />
      <Route path="delete" element={<TiendaDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default TiendaRoutes;
