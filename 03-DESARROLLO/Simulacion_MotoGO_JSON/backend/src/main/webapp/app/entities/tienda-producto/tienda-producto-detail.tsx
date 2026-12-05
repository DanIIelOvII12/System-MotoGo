import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_LOCAL_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './tienda-producto.reducer';

export const TiendaProductoDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const tiendaProductoEntity = useAppSelector(state => state.tiendaProducto.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="tiendaProductoDetailsHeading">Tienda Producto</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{tiendaProductoEntity.id}</dd>
          <dt>
            <span id="precio">Precio</span>
          </dt>
          <dd>{tiendaProductoEntity.precio}</dd>
          <dt>
            <span id="stock">Stock</span>
          </dt>
          <dd>{tiendaProductoEntity.stock}</dd>
          <dt>
            <span id="garantiaDias">Garantia Dias</span>
          </dt>
          <dd>{tiendaProductoEntity.garantiaDias}</dd>
          <dt>
            <span id="estado">Estado</span>
          </dt>
          <dd>{tiendaProductoEntity.estado}</dd>
          <dt>
            <span id="fechaPublicacion">Fecha Publicacion</span>
          </dt>
          <dd>
            {tiendaProductoEntity.fechaPublicacion ? (
              <TextFormat value={tiendaProductoEntity.fechaPublicacion} type="date" format={APP_LOCAL_DATE_FORMAT} />
            ) : null}
          </dd>
          <dt>
            <span id="fechaActualizacion">Fecha Actualizacion</span>
          </dt>
          <dd>
            {tiendaProductoEntity.fechaActualizacion ? (
              <TextFormat value={tiendaProductoEntity.fechaActualizacion} type="date" format={APP_LOCAL_DATE_FORMAT} />
            ) : null}
          </dd>
          <dt>Tienda</dt>
          <dd>{tiendaProductoEntity.tienda ? tiendaProductoEntity.tienda.nomTienda : ''}</dd>
          <dt>Producto</dt>
          <dd>{tiendaProductoEntity.producto ? tiendaProductoEntity.producto.nombre : ''}</dd>
        </dl>
        <Button as={Link as any} to="/tienda-producto" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/tienda-producto/${tiendaProductoEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default TiendaProductoDetail;
