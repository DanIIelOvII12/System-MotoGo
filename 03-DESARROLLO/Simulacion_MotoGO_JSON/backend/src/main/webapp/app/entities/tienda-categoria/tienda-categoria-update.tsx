import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { ValidatedField, ValidatedForm } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getCategoriaProductos } from 'app/entities/categoria-producto/categoria-producto.reducer';
import { getEntities as getTiendas } from 'app/entities/tienda/tienda.reducer';

import { createEntity, getEntity, reset, updateEntity } from './tienda-categoria.reducer';

export const TiendaCategoriaUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const tiendas = useAppSelector(state => state.tienda.entities);
  const categoriaProductos = useAppSelector(state => state.categoriaProducto.entities);
  const tiendaCategoriaEntity = useAppSelector(state => state.tiendaCategoria.entity);
  const loading = useAppSelector(state => state.tiendaCategoria.loading);
  const updating = useAppSelector(state => state.tiendaCategoria.updating);
  const updateSuccess = useAppSelector(state => state.tiendaCategoria.updateSuccess);

  const handleClose = () => {
    navigate(`/tienda-categoria${location.search}`);
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getTiendas({}));
    dispatch(getCategoriaProductos({}));
  }, []);

  useEffect(() => {
    if (updateSuccess) {
      handleClose();
    }
  }, [updateSuccess]);

  const saveEntity = values => {
    if (values.id !== undefined && typeof values.id !== 'number') {
      values.id = Number(values.id);
    }

    const entity = {
      ...tiendaCategoriaEntity,
      ...values,
      tienda: tiendas.find(it => it.id.toString() === values.tienda?.toString()),
      categoriaProducto: categoriaProductos.find(it => it.id.toString() === values.categoriaProducto?.toString()),
    };

    if (isNew) {
      dispatch(createEntity(entity));
    } else {
      dispatch(updateEntity(entity));
    }
  };

  const defaultValues = () =>
    isNew
      ? {}
      : {
          ...tiendaCategoriaEntity,
          tienda: tiendaCategoriaEntity?.tienda?.id,
          categoriaProducto: tiendaCategoriaEntity?.categoriaProducto?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="motoGoApp.tiendaCategoria.home.createOrEditLabel" data-cy="TiendaCategoriaCreateUpdateHeading">
            Crear o editar Tienda Categoria
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm mode="all" defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew && <ValidatedField name="id" required readOnly id="tienda-categoria-id" label="ID" validate={{ required: true }} />}
              <ValidatedField id="tienda-categoria-tienda" name="tienda" data-cy="tienda" label="Tienda" type="select" required>
                <option value="" key="0" />
                {tiendas
                  ? tiendas.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.id}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <ValidatedField
                id="tienda-categoria-categoriaProducto"
                name="categoriaProducto"
                data-cy="categoriaProducto"
                label="Categoria Producto"
                type="select"
                required
              >
                <option value="" key="0" />
                {categoriaProductos
                  ? categoriaProductos.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.id}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/tienda-categoria" replace variant="info">
                <FontAwesomeIcon icon="arrow-left" />
                &nbsp;
                <span className="d-none d-md-inline">Volver</span>
              </Button>
              &nbsp;
              <Button variant="primary" id="save-entity" data-cy="entityCreateSaveButton" type="submit" disabled={updating}>
                <FontAwesomeIcon icon="save" />
                &nbsp; Guardar
              </Button>
            </ValidatedForm>
          )}
        </Col>
      </Row>
    </div>
  );
};

export default TiendaCategoriaUpdate;
