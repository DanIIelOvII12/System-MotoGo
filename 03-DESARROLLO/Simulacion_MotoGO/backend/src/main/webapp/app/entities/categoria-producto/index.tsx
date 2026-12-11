import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import CategoriaProducto from './categoria-producto';
import CategoriaProductoDeleteDialog from './categoria-producto-delete-dialog';
import CategoriaProductoDetail from './categoria-producto-detail';
import CategoriaProductoUpdate from './categoria-producto-update';

const CategoriaProductoRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<CategoriaProducto />} />
    <Route path="new" element={<CategoriaProductoUpdate />} />
    <Route path=":id">
      <Route index element={<CategoriaProductoDetail />} />
      <Route path="edit" element={<CategoriaProductoUpdate />} />
      <Route path="delete" element={<CategoriaProductoDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default CategoriaProductoRoutes;
