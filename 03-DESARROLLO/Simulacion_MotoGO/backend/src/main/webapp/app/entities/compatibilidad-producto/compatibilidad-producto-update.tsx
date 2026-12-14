import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { ValidatedField, ValidatedForm } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getModeloMotos } from 'app/entities/modelo-moto/modelo-moto.reducer';
import { getEntities as getProductos } from 'app/entities/producto/producto.reducer';

import { createEntity, getEntity, reset, updateEntity } from './compatibilidad-producto.reducer';

export const CompatibilidadProductoUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const productos = useAppSelector(state => state.producto.entities);
  const modeloMotos = useAppSelector(state => state.modeloMoto.entities);
  const compatibilidadProductoEntity = useAppSelector(state => state.compatibilidadProducto.entity);
  const loading = useAppSelector(state => state.compatibilidadProducto.loading);
  const updating = useAppSelector(state => state.compatibilidadProducto.updating);
  const updateSuccess = useAppSelector(state => state.compatibilidadProducto.updateSuccess);

  const handleClose = () => {
    navigate(`/compatibilidad-producto${location.search}`);
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getProductos({}));
    dispatch(getModeloMotos({}));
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
      ...compatibilidadProductoEntity,
      ...values,
      producto: productos.find(it => it.id.toString() === values.producto?.toString()),
      modeloMoto: modeloMotos.find(it => it.id.toString() === values.modeloMoto?.toString()),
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
          ...compatibilidadProductoEntity,
          producto: compatibilidadProductoEntity?.producto?.id,
          modeloMoto: compatibilidadProductoEntity?.modeloMoto?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="motoGoApp.compatibilidadProducto.home.createOrEditLabel" data-cy="CompatibilidadProductoCreateUpdateHeading">
            Crear o editar Compatibilidad Producto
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
                <ValidatedField name="id" required readOnly id="compatibilidad-producto-id" label="ID" validate={{ required: true }} />
              )}
              <ValidatedField
                id="compatibilidad-producto-producto"
                name="producto"
                data-cy="producto"
                label="Producto"
                type="select"
                required
              >
                <option value="" key="0" />
                {productos
                  ? productos.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.id}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <ValidatedField
                id="compatibilidad-producto-modeloMoto"
                name="modeloMoto"
                data-cy="modeloMoto"
                label="Modelo Moto"
                type="select"
                required
              >
                <option value="" key="0" />
                {modeloMotos
                  ? modeloMotos.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.id}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <Button
                as={Link as any}
                id="cancel-save"
                data-cy="entityCreateCancelButton"
                to="/compatibilidad-producto"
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

export default CompatibilidadProductoUpdate;
