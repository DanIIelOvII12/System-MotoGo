import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Link, useParams } from 'react-router';
import {} from 'react-jhipster';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './tipo-vehiculo.reducer';

export const TipoVehiculoDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const tipoVehiculoEntity = useAppSelector(state => state.tipoVehiculo.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="tipoVehiculoDetailsHeading">Tipo Vehiculo</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{tipoVehiculoEntity.id}</dd>
          <dt>
            <span id="nomVehiculo">Nom Vehiculo</span>
          </dt>
          <dd>{tipoVehiculoEntity.nomVehiculo}</dd>
          <dt>
            <span id="activo">Activo</span>
          </dt>
          <dd>{tipoVehiculoEntity.activo ? 'true' : 'false'}</dd>
        </dl>
        <Button as={Link as any} to="/tipo-vehiculo" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/tipo-vehiculo/${tipoVehiculoEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default TipoVehiculoDetail;
