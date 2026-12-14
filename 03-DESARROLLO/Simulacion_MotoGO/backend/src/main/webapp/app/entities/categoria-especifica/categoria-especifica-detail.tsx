import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Link, useParams } from 'react-router';
import {} from 'react-jhipster';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './categoria-especifica.reducer';

export const CategoriaEspecificaDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const categoriaEspecificaEntity = useAppSelector(state => state.categoriaEspecifica.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="categoriaEspecificaDetailsHeading">Categoria Especifica</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{categoriaEspecificaEntity.id}</dd>
          <dt>
            <span id="nombre">Nombre</span>
          </dt>
          <dd>{categoriaEspecificaEntity.nombre}</dd>
          <dt>
            <span id="descripcion">Descripcion</span>
          </dt>
          <dd>{categoriaEspecificaEntity.descripcion}</dd>
          <dt>
            <span id="activo">Activo</span>
          </dt>
          <dd>{categoriaEspecificaEntity.activo ? 'true' : 'false'}</dd>
          <dt>Categoria Producto</dt>
          <dd>{categoriaEspecificaEntity.categoriaProducto ? categoriaEspecificaEntity.categoriaProducto.nombre : ''}</dd>
        </dl>
        <Button as={Link as any} to="/categoria-especifica" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/categoria-especifica/${categoriaEspecificaEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default CategoriaEspecificaDetail;
