import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Link, useParams } from 'react-router';
import {} from 'react-jhipster';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './tienda-categoria.reducer';

export const TiendaCategoriaDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const tiendaCategoriaEntity = useAppSelector(state => state.tiendaCategoria.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="tiendaCategoriaDetailsHeading">Tienda Categoria</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{tiendaCategoriaEntity.id}</dd>
          <dt>Tienda</dt>
          <dd>{tiendaCategoriaEntity.tienda ? tiendaCategoriaEntity.tienda.id : ''}</dd>
          <dt>Categoria Producto</dt>
          <dd>{tiendaCategoriaEntity.categoriaProducto ? tiendaCategoriaEntity.categoriaProducto.id : ''}</dd>
        </dl>
        <Button as={Link as any} to="/tienda-categoria" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/tienda-categoria/${tiendaCategoriaEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default TiendaCategoriaDetail;
