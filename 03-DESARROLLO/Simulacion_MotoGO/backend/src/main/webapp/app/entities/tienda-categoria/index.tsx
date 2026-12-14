import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import TiendaCategoria from './tienda-categoria';
import TiendaCategoriaDeleteDialog from './tienda-categoria-delete-dialog';
import TiendaCategoriaDetail from './tienda-categoria-detail';
import TiendaCategoriaUpdate from './tienda-categoria-update';

const TiendaCategoriaRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<TiendaCategoria />} />
    <Route path="new" element={<TiendaCategoriaUpdate />} />
    <Route path=":id">
      <Route index element={<TiendaCategoriaDetail />} />
      <Route path="edit" element={<TiendaCategoriaUpdate />} />
      <Route path="delete" element={<TiendaCategoriaDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default TiendaCategoriaRoutes;
