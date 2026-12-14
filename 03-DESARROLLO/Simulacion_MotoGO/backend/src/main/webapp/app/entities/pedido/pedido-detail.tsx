import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_LOCAL_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './pedido.reducer';

export const PedidoDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const pedidoEntity = useAppSelector(state => state.pedido.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="pedidoDetailsHeading">Pedido</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{pedidoEntity.id}</dd>
          <dt>
            <span id="fechaRegistro">Fecha Registro</span>
          </dt>
          <dd>
            {pedidoEntity.fechaRegistro ? (
              <TextFormat value={pedidoEntity.fechaRegistro} type="date" format={APP_LOCAL_DATE_FORMAT} />
            ) : null}
          </dd>
          <dt>
            <span id="estado">Estado</span>
          </dt>
          <dd>{pedidoEntity.estado}</dd>
          <dt>Cliente</dt>
          <dd>{pedidoEntity.cliente ? pedidoEntity.cliente.numeroDocumento : ''}</dd>
          <dt>Direccion</dt>
          <dd>{pedidoEntity.direccion ? pedidoEntity.direccion.direccion : ''}</dd>
          <dt>Carrito Detalle</dt>
          <dd>{pedidoEntity.carritoDetalle ? pedidoEntity.carritoDetalle.subtotal : ''}</dd>
        </dl>
        <Button as={Link as any} to="/pedido" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/pedido/${pedidoEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default PedidoDetail;
