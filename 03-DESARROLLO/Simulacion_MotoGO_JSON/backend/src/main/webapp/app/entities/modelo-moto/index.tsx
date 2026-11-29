import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import ModeloMoto from './modelo-moto';
import ModeloMotoDeleteDialog from './modelo-moto-delete-dialog';
import ModeloMotoDetail from './modelo-moto-detail';
import ModeloMotoUpdate from './modelo-moto-update';

const ModeloMotoRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<ModeloMoto />} />
    <Route path="new" element={<ModeloMotoUpdate />} />
    <Route path=":id">
      <Route index element={<ModeloMotoDetail />} />
      <Route path="edit" element={<ModeloMotoUpdate />} />
      <Route path="delete" element={<ModeloMotoDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default ModeloMotoRoutes;
