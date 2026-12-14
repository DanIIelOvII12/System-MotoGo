import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { ValidatedField, ValidatedForm } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getCarritoDetalles } from 'app/entities/carrito-detalle/carrito-detalle.reducer';
import { getEntities as getClientes } from 'app/entities/cliente/cliente.reducer';
import { getEntities as getDireccions } from 'app/entities/direccion/direccion.reducer';
import { Estado } from 'app/shared/model/enumerations/estado.model';

import { createEntity, getEntity, reset, updateEntity } from './pedido.reducer';

export const PedidoUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const clientes = useAppSelector(state => state.cliente.entities);
  const direccions = useAppSelector(state => state.direccion.entities);
  const carritoDetalles = useAppSelector(state => state.carritoDetalle.entities);
  const pedidoEntity = useAppSelector(state => state.pedido.entity);
  const loading = useAppSelector(state => state.pedido.loading);
  const updating = useAppSelector(state => state.pedido.updating);
  const updateSuccess = useAppSelector(state => state.pedido.updateSuccess);
  const estadoValues = Object.keys(Estado);

  const handleClose = () => {
    navigate(`/pedido${location.search}`);
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getClientes({}));
    dispatch(getDireccions({}));
    dispatch(getCarritoDetalles({}));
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
      ...pedidoEntity,
      ...values,
      cliente: clientes.find(it => it.id.toString() === values.cliente?.toString()),
      direccion: direccions.find(it => it.id.toString() === values.direccion?.toString()),
      carritoDetalle: carritoDetalles.find(it => it.id.toString() === values.carritoDetalle?.toString()),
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
          ...pedidoEntity,
          cliente: pedidoEntity?.cliente?.id,
          direccion: pedidoEntity?.direccion?.id,
          carritoDetalle: pedidoEntity?.carritoDetalle?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="motoGoApp.pedido.home.createOrEditLabel" data-cy="PedidoCreateUpdateHeading">
            Crear o editar Pedido
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm mode="all" defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew && <ValidatedField name="id" required readOnly id="pedido-id" label="ID" validate={{ required: true }} />}
              <ValidatedField
                label="Fecha Registro"
                id="pedido-fechaRegistro"
                name="fechaRegistro"
                data-cy="fechaRegistro"
                type="date"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                }}
              />
              <ValidatedField label="Estado" id="pedido-estado" name="estado" data-cy="estado" type="select">
                {estadoValues.map(estado => (
                  <option value={estado} key={estado}>
                    {estado}
                  </option>
                ))}
              </ValidatedField>
              <ValidatedField id="pedido-cliente" name="cliente" data-cy="cliente" label="Cliente" type="select" required>
                <option value="" key="0" />
                {clientes
                  ? clientes.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.numeroDocumento}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <ValidatedField id="pedido-direccion" name="direccion" data-cy="direccion" label="Direccion" type="select" required>
                <option value="" key="0" />
                {direccions
                  ? direccions.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.direccion}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <ValidatedField
                id="pedido-carritoDetalle"
                name="carritoDetalle"
                data-cy="carritoDetalle"
                label="Carrito Detalle"
                type="select"
                required
              >
                <option value="" key="0" />
                {carritoDetalles
                  ? carritoDetalles.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.subtotal}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/pedido" replace variant="info">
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

export default PedidoUpdate;
