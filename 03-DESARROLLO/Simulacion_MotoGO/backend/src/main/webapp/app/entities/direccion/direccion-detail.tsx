import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_LOCAL_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './direccion.reducer';

export const DireccionDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const direccionEntity = useAppSelector(state => state.direccion.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="direccionDetailsHeading">Direccion</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{direccionEntity.id}</dd>
          <dt>
            <span id="tipoLugar">Tipo Lugar</span>
          </dt>
          <dd>{direccionEntity.tipoLugar}</dd>
          <dt>
            <span id="direccion">Direccion</span>
          </dt>
          <dd>{direccionEntity.direccion}</dd>
          <dt>
            <span id="barrio">Barrio</span>
          </dt>
          <dd>{direccionEntity.barrio}</dd>
          <dt>
            <span id="codigoPostal">Codigo Postal</span>
          </dt>
          <dd>{direccionEntity.codigoPostal}</dd>
          <dt>
            <span id="info">Info</span>
          </dt>
          <dd>{direccionEntity.info}</dd>
          <dt>
            <span id="fechaRegistro">Fecha Registro</span>
          </dt>
          <dd>
            {direccionEntity.fechaRegistro ? (
              <TextFormat value={direccionEntity.fechaRegistro} type="date" format={APP_LOCAL_DATE_FORMAT} />
            ) : null}
          </dd>
          <dt>Cliente</dt>
          <dd>{direccionEntity.cliente ? direccionEntity.cliente.numeroDocumento : ''}</dd>
          <dt>Ciudad</dt>
          <dd>{direccionEntity.ciudad ? direccionEntity.ciudad.nombreCiudad : ''}</dd>
        </dl>
        <Button as={Link as any} to="/direccion" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/direccion/${direccionEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default DireccionDetail;
