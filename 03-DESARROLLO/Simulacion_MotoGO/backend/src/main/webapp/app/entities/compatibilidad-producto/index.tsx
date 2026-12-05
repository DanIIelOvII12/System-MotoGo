import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import CompatibilidadProducto from './compatibilidad-producto';
import CompatibilidadProductoDeleteDialog from './compatibilidad-producto-delete-dialog';
import CompatibilidadProductoDetail from './compatibilidad-producto-detail';
import CompatibilidadProductoUpdate from './compatibilidad-producto-update';

const CompatibilidadProductoRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<CompatibilidadProducto />} />
    <Route path="new" element={<CompatibilidadProductoUpdate />} />
    <Route path=":id">
      <Route index element={<CompatibilidadProductoDetail />} />
      <Route path="edit" element={<CompatibilidadProductoUpdate />} />
      <Route path="delete" element={<CompatibilidadProductoDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default CompatibilidadProductoRoutes;
