import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { ValidatedField, ValidatedForm, isNumber } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getProductos } from 'app/entities/producto/producto.reducer';
import { getEntities as getTiendas } from 'app/entities/tienda/tienda.reducer';
import { Estado } from 'app/shared/model/enumerations/estado.model';

import { createEntity, getEntity, reset, updateEntity } from './tienda-producto.reducer';

export const TiendaProductoUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const tiendas = useAppSelector(state => state.tienda.entities);
  const productos = useAppSelector(state => state.producto.entities);
  const tiendaProductoEntity = useAppSelector(state => state.tiendaProducto.entity);
  const loading = useAppSelector(state => state.tiendaProducto.loading);
  const updating = useAppSelector(state => state.tiendaProducto.updating);
  const updateSuccess = useAppSelector(state => state.tiendaProducto.updateSuccess);
  const estadoValues = Object.keys(Estado);

  const handleClose = () => {
    navigate(`/tienda-producto${location.search}`);
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getTiendas({}));
    dispatch(getProductos({}));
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
    if (values.precio !== undefined && typeof values.precio !== 'number') {
      values.precio = Number(values.precio);
    }
    if (values.stock !== undefined && typeof values.stock !== 'number') {
      values.stock = Number(values.stock);
    }
    if (values.garantiaDias !== undefined && typeof values.garantiaDias !== 'number') {
      values.garantiaDias = Number(values.garantiaDias);
    }

    const entity = {
      ...tiendaProductoEntity,
      ...values,
      tienda: tiendas.find(it => it.id.toString() === values.tienda?.toString()),
      producto: productos.find(it => it.id.toString() === values.producto?.toString()),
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
          estado: 'ACTIVO',
          ...tiendaProductoEntity,
          tienda: tiendaProductoEntity?.tienda?.id,
          producto: tiendaProductoEntity?.producto?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="motoGoApp.tiendaProducto.home.createOrEditLabel" data-cy="TiendaProductoCreateUpdateHeading">
            Crear o editar Tienda Producto
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm mode="all" defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew && <ValidatedField name="id" required readOnly id="tienda-producto-id" label="ID" validate={{ required: true }} />}
              <ValidatedField
                label="Precio"
                id="tienda-producto-precio"
                name="precio"
                data-cy="precio"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  validate: v => isNumber(v) || 'Este campo debe ser un número.',
                }}
              />
              <ValidatedField
                label="Stock"
                id="tienda-producto-stock"
                name="stock"
                data-cy="stock"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  validate: v => isNumber(v) || 'Este campo debe ser un número.',
                }}
              />
              <ValidatedField
                label="Garantia Dias"
                id="tienda-producto-garantiaDias"
                name="garantiaDias"
                data-cy="garantiaDias"
                type="text"
              />
              <ValidatedField label="Estado" id="tienda-producto-estado" name="estado" data-cy="estado" type="select">
                {estadoValues.map(estado => (
                  <option value={estado} key={estado}>
                    {estado}
                  </option>
                ))}
              </ValidatedField>
              <ValidatedField
                label="Fecha Publicacion"
                id="tienda-producto-fechaPublicacion"
                name="fechaPublicacion"
                data-cy="fechaPublicacion"
                type="date"
              />
              <ValidatedField
                label="Fecha Actualizacion"
                id="tienda-producto-fechaActualizacion"
                name="fechaActualizacion"
                data-cy="fechaActualizacion"
                type="date"
              />
              <ValidatedField id="tienda-producto-tienda" name="tienda" data-cy="tienda" label="Tienda" type="select" required>
                <option value="" key="0" />
                {tiendas
                  ? tiendas.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.nomTienda}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <ValidatedField id="tienda-producto-producto" name="producto" data-cy="producto" label="Producto" type="select" required>
                <option value="" key="0" />
                {productos
                  ? productos.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.nombre}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/tienda-producto" replace variant="info">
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

export default TiendaProductoUpdate;
