import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import Ciudad from './ciudad';
import CiudadDeleteDialog from './ciudad-delete-dialog';
import CiudadDetail from './ciudad-detail';
import CiudadUpdate from './ciudad-update';

const CiudadRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<Ciudad />} />
    <Route path="new" element={<CiudadUpdate />} />
    <Route path=":id">
      <Route index element={<CiudadDetail />} />
      <Route path="edit" element={<CiudadUpdate />} />
      <Route path="delete" element={<CiudadDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default CiudadRoutes;
