import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import MarcaMoto from './marca-moto';
import MarcaMotoDeleteDialog from './marca-moto-delete-dialog';
import MarcaMotoDetail from './marca-moto-detail';
import MarcaMotoUpdate from './marca-moto-update';

const MarcaMotoRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<MarcaMoto />} />
    <Route path="new" element={<MarcaMotoUpdate />} />
    <Route path=":id">
      <Route index element={<MarcaMotoDetail />} />
      <Route path="edit" element={<MarcaMotoUpdate />} />
      <Route path="delete" element={<MarcaMotoDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default MarcaMotoRoutes;
