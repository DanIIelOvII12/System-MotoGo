import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Link, useParams } from 'react-router';
import {} from 'react-jhipster';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './modelo-moto.reducer';

export const ModeloMotoDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const modeloMotoEntity = useAppSelector(state => state.modeloMoto.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="modeloMotoDetailsHeading">Modelo Moto</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{modeloMotoEntity.id}</dd>
          <dt>
            <span id="nombreModelo">Nombre Modelo</span>
          </dt>
          <dd>{modeloMotoEntity.nombreModelo}</dd>
          <dt>
            <span id="cilindraje">Cilindraje</span>
          </dt>
          <dd>{modeloMotoEntity.cilindraje}</dd>
          <dt>Marca Moto</dt>
          <dd>{modeloMotoEntity.marcaMoto ? modeloMotoEntity.marcaMoto.nombre : ''}</dd>
        </dl>
        <Button as={Link as any} to="/modelo-moto" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/modelo-moto/${modeloMotoEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default ModeloMotoDetail;
