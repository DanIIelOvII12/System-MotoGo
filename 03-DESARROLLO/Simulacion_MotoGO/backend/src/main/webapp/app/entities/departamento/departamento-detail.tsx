import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Link, useParams } from 'react-router';
import {} from 'react-jhipster';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './departamento.reducer';

export const DepartamentoDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const departamentoEntity = useAppSelector(state => state.departamento.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="departamentoDetailsHeading">Departamento</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{departamentoEntity.id}</dd>
          <dt>
            <span id="nombreDepartamento">Nombre Departamento</span>
          </dt>
          <dd>{departamentoEntity.nombreDepartamento}</dd>
          <dt>
            <span id="capital">Capital</span>
          </dt>
          <dd>{departamentoEntity.capital}</dd>
        </dl>
        <Button as={Link as any} to="/departamento" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/departamento/${departamentoEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default DepartamentoDetail;
