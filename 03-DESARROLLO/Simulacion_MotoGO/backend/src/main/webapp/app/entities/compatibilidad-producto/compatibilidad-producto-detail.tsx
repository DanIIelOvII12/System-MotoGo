import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Link, useParams } from 'react-router';
import {} from 'react-jhipster';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './compatibilidad-producto.reducer';

export const CompatibilidadProductoDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const compatibilidadProductoEntity = useAppSelector(state => state.compatibilidadProducto.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="compatibilidadProductoDetailsHeading">Compatibilidad Producto</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{compatibilidadProductoEntity.id}</dd>
          <dt>Producto</dt>
          <dd>{compatibilidadProductoEntity.producto ? compatibilidadProductoEntity.producto.id : ''}</dd>
          <dt>Modelo Moto</dt>
          <dd>{compatibilidadProductoEntity.modeloMoto ? compatibilidadProductoEntity.modeloMoto.id : ''}</dd>
        </dl>
        <Button as={Link as any} to="/compatibilidad-producto" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/compatibilidad-producto/${compatibilidadProductoEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default CompatibilidadProductoDetail;
