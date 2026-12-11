import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_LOCAL_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './carrito-detalle.reducer';

export const CarritoDetalleDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const carritoDetalleEntity = useAppSelector(state => state.carritoDetalle.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="carritoDetalleDetailsHeading">Carrito Detalle</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{carritoDetalleEntity.id}</dd>
          <dt>
            <span id="cantidad">Cantidad</span>
          </dt>
          <dd>{carritoDetalleEntity.cantidad}</dd>
          <dt>
            <span id="precioUnitario">Precio Unitario</span>
          </dt>
          <dd>{carritoDetalleEntity.precioUnitario}</dd>
          <dt>
            <span id="subtotal">Subtotal</span>
          </dt>
          <dd>{carritoDetalleEntity.subtotal}</dd>
          <dt>
            <span id="fechaAgregado">Fecha Agregado</span>
          </dt>
          <dd>
            {carritoDetalleEntity.fechaAgregado ? (
              <TextFormat value={carritoDetalleEntity.fechaAgregado} type="date" format={APP_LOCAL_DATE_FORMAT} />
            ) : null}
          </dd>
          <dt>Tienda Producto</dt>
          <dd>{carritoDetalleEntity.tiendaProducto ? carritoDetalleEntity.tiendaProducto.id : ''}</dd>
          <dt>Carrito</dt>
          <dd>{carritoDetalleEntity.carrito ? carritoDetalleEntity.carrito.id : ''}</dd>
        </dl>
        <Button as={Link as any} to="/carrito-detalle" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/carrito-detalle/${carritoDetalleEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default CarritoDetalleDetail;
