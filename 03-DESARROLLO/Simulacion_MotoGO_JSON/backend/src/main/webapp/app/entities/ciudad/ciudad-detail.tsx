import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Link, useParams } from 'react-router';
import {} from 'react-jhipster';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './ciudad.reducer';

export const CiudadDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const ciudadEntity = useAppSelector(state => state.ciudad.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="ciudadDetailsHeading">Ciudad</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{ciudadEntity.id}</dd>
          <dt>
            <span id="nombreCiudad">Nombre Ciudad</span>
          </dt>
          <dd>{ciudadEntity.nombreCiudad}</dd>
          <dt>Departamento</dt>
          <dd>{ciudadEntity.departamento ? ciudadEntity.departamento.nombreDepartamento : ''}</dd>
        </dl>
        <Button as={Link as any} to="/ciudad" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/ciudad/${ciudadEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default CiudadDetail;
