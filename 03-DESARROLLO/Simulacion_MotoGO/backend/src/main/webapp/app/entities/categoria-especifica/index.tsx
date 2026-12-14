import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import CategoriaEspecifica from './categoria-especifica';
import CategoriaEspecificaDeleteDialog from './categoria-especifica-delete-dialog';
import CategoriaEspecificaDetail from './categoria-especifica-detail';
import CategoriaEspecificaUpdate from './categoria-especifica-update';

const CategoriaEspecificaRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<CategoriaEspecifica />} />
    <Route path="new" element={<CategoriaEspecificaUpdate />} />
    <Route path=":id">
      <Route index element={<CategoriaEspecificaDetail />} />
      <Route path="edit" element={<CategoriaEspecificaUpdate />} />
      <Route path="delete" element={<CategoriaEspecificaDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default CategoriaEspecificaRoutes;
