import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import TiendaProducto from './tienda-producto';
import TiendaProductoDeleteDialog from './tienda-producto-delete-dialog';
import TiendaProductoDetail from './tienda-producto-detail';
import TiendaProductoUpdate from './tienda-producto-update';

const TiendaProductoRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<TiendaProducto />} />
    <Route path="new" element={<TiendaProductoUpdate />} />
    <Route path=":id">
      <Route index element={<TiendaProductoDetail />} />
      <Route path="edit" element={<TiendaProductoUpdate />} />
      <Route path="delete" element={<TiendaProductoDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default TiendaProductoRoutes;
