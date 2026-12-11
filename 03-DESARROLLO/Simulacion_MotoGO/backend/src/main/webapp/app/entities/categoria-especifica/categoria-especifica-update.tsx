import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { ValidatedField, ValidatedForm } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getCategoriaProductos } from 'app/entities/categoria-producto/categoria-producto.reducer';

import { createEntity, getEntity, reset, updateEntity } from './categoria-especifica.reducer';

export const CategoriaEspecificaUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const categoriaProductos = useAppSelector(state => state.categoriaProducto.entities);
  const categoriaEspecificaEntity = useAppSelector(state => state.categoriaEspecifica.entity);
  const loading = useAppSelector(state => state.categoriaEspecifica.loading);
  const updating = useAppSelector(state => state.categoriaEspecifica.updating);
  const updateSuccess = useAppSelector(state => state.categoriaEspecifica.updateSuccess);

  const handleClose = () => {
    navigate(`/categoria-especifica${location.search}`);
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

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
      ...categoriaEspecificaEntity,
      ...values,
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
          ...categoriaEspecificaEntity,
          categoriaProducto: categoriaEspecificaEntity?.categoriaProducto?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="motoGoApp.categoriaEspecifica.home.createOrEditLabel" data-cy="CategoriaEspecificaCreateUpdateHeading">
            Crear o editar Categoria Especifica
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm mode="all" defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew && (
                <ValidatedField name="id" required readOnly id="categoria-especifica-id" label="ID" validate={{ required: true }} />
              )}
              <ValidatedField
                label="Nombre"
                id="categoria-especifica-nombre"
                name="nombre"
                data-cy="nombre"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  maxLength: { value: 100, message: 'Este campo no puede superar más de 100 caracteres.' },
                }}
              />
              <ValidatedField
                label="Descripcion"
                id="categoria-especifica-descripcion"
                name="descripcion"
                data-cy="descripcion"
                type="text"
                validate={{
                  maxLength: { value: 255, message: 'Este campo no puede superar más de 255 caracteres.' },
                }}
              />
              <ValidatedField label="Activo" id="categoria-especifica-activo" name="activo" data-cy="activo" check type="checkbox" />
              <ValidatedField
                id="categoria-especifica-categoriaProducto"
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
                        {otherEntity.nombre}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <Button
                as={Link as any}
                id="cancel-save"
                data-cy="entityCreateCancelButton"
                to="/categoria-especifica"
                replace
                variant="info"
              >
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

export default CategoriaEspecificaUpdate;
