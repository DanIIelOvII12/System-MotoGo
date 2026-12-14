import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { ValidatedField, ValidatedForm, isNumber } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getCarritos } from 'app/entities/carrito/carrito.reducer';
import { getEntities as getTiendaProductos } from 'app/entities/tienda-producto/tienda-producto.reducer';

import { createEntity, getEntity, reset, updateEntity } from './carrito-detalle.reducer';

export const CarritoDetalleUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const tiendaProductos = useAppSelector(state => state.tiendaProducto.entities);
  const carritos = useAppSelector(state => state.carrito.entities);
  const carritoDetalleEntity = useAppSelector(state => state.carritoDetalle.entity);
  const loading = useAppSelector(state => state.carritoDetalle.loading);
  const updating = useAppSelector(state => state.carritoDetalle.updating);
  const updateSuccess = useAppSelector(state => state.carritoDetalle.updateSuccess);

  const handleClose = () => {
    navigate(`/carrito-detalle${location.search}`);
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getTiendaProductos({}));
    dispatch(getCarritos({}));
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
    if (values.cantidad !== undefined && typeof values.cantidad !== 'number') {
      values.cantidad = Number(values.cantidad);
    }
    if (values.precioUnitario !== undefined && typeof values.precioUnitario !== 'number') {
      values.precioUnitario = Number(values.precioUnitario);
    }
    if (values.subtotal !== undefined && typeof values.subtotal !== 'number') {
      values.subtotal = Number(values.subtotal);
    }

    const entity = {
      ...carritoDetalleEntity,
      ...values,
      tiendaProducto: tiendaProductos.find(it => it.id.toString() === values.tiendaProducto?.toString()),
      carrito: carritos.find(it => it.id.toString() === values.carrito?.toString()),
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
          ...carritoDetalleEntity,
          tiendaProducto: carritoDetalleEntity?.tiendaProducto?.id,
          carrito: carritoDetalleEntity?.carrito?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="motoGoApp.carritoDetalle.home.createOrEditLabel" data-cy="CarritoDetalleCreateUpdateHeading">
            Crear o editar Carrito Detalle
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm mode="all" defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew && <ValidatedField name="id" required readOnly id="carrito-detalle-id" label="ID" validate={{ required: true }} />}
              <ValidatedField
                label="Cantidad"
                id="carrito-detalle-cantidad"
                name="cantidad"
                data-cy="cantidad"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  validate: v => isNumber(v) || 'Este campo debe ser un número.',
                }}
              />
              <ValidatedField
                label="Precio Unitario"
                id="carrito-detalle-precioUnitario"
                name="precioUnitario"
                data-cy="precioUnitario"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  validate: v => isNumber(v) || 'Este campo debe ser un número.',
                }}
              />
              <ValidatedField
                label="Subtotal"
                id="carrito-detalle-subtotal"
                name="subtotal"
                data-cy="subtotal"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  validate: v => isNumber(v) || 'Este campo debe ser un número.',
                }}
              />
              <ValidatedField
                label="Fecha Agregado"
                id="carrito-detalle-fechaAgregado"
                name="fechaAgregado"
                data-cy="fechaAgregado"
                type="date"
              />
              <ValidatedField
                id="carrito-detalle-tiendaProducto"
                name="tiendaProducto"
                data-cy="tiendaProducto"
                label="Tienda Producto"
                type="select"
                required
              >
                <option value="" key="0" />
                {tiendaProductos
                  ? tiendaProductos.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.id}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <ValidatedField id="carrito-detalle-carrito" name="carrito" data-cy="carrito" label="Carrito" type="select" required>
                <option value="" key="0" />
                {carritos
                  ? carritos.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.id}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/carrito-detalle" replace variant="info">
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

export default CarritoDetalleUpdate;
