import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { ValidatedField, ValidatedForm, isNumber } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getMetodoPagos } from 'app/entities/metodo-pago/metodo-pago.reducer';
import { getEntities as getPedidos } from 'app/entities/pedido/pedido.reducer';
import { EstadoPAGO } from 'app/shared/model/enumerations/estado-pago.model';

import { createEntity, getEntity, reset, updateEntity } from './pago.reducer';

export const PagoUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const pedidos = useAppSelector(state => state.pedido.entities);
  const metodoPagos = useAppSelector(state => state.metodoPago.entities);
  const pagoEntity = useAppSelector(state => state.pago.entity);
  const loading = useAppSelector(state => state.pago.loading);
  const updating = useAppSelector(state => state.pago.updating);
  const updateSuccess = useAppSelector(state => state.pago.updateSuccess);
  const estadoPAGOValues = Object.keys(EstadoPAGO);

  const handleClose = () => {
    navigate(`/pago${location.search}`);
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getPedidos({}));
    dispatch(getMetodoPagos({}));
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
    if (values.valorPagado !== undefined && typeof values.valorPagado !== 'number') {
      values.valorPagado = Number(values.valorPagado);
    }

    const entity = {
      ...pagoEntity,
      ...values,
      pedido: pedidos.find(it => it.id.toString() === values.pedido?.toString()),
      metodoPago: metodoPagos.find(it => it.id.toString() === values.metodoPago?.toString()),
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
          estadoPago: 'APROBADO',
          ...pagoEntity,
          pedido: pagoEntity?.pedido?.id,
          metodoPago: pagoEntity?.metodoPago?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="motoGoApp.pago.home.createOrEditLabel" data-cy="PagoCreateUpdateHeading">
            Crear o editar Pago
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm mode="all" defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew && <ValidatedField name="id" required readOnly id="pago-id" label="ID" validate={{ required: true }} />}
              <ValidatedField
                label="Referencia Pago"
                id="pago-referenciaPago"
                name="referenciaPago"
                data-cy="referenciaPago"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  maxLength: { value: 100, message: 'Este campo no puede superar más de 100 caracteres.' },
                }}
              />
              <ValidatedField
                label="Valor Pagado"
                id="pago-valorPagado"
                name="valorPagado"
                data-cy="valorPagado"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  validate: v => isNumber(v) || 'Este campo debe ser un número.',
                }}
              />
              <ValidatedField
                label="Fecha Pago"
                id="pago-fechaPago"
                name="fechaPago"
                data-cy="fechaPago"
                type="date"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                }}
              />
              <ValidatedField label="Estado Pago" id="pago-estadoPago" name="estadoPago" data-cy="estadoPago" type="select">
                {estadoPAGOValues.map(estadoPAGO => (
                  <option value={estadoPAGO} key={estadoPAGO}>
                    {estadoPAGO}
                  </option>
                ))}
              </ValidatedField>
              <ValidatedField label="Observaciones" id="pago-observaciones" name="observaciones" data-cy="observaciones" type="text" />
              <ValidatedField id="pago-pedido" name="pedido" data-cy="pedido" label="Pedido" type="select" required>
                <option value="" key="0" />
                {pedidos
                  ? pedidos.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.estado}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <ValidatedField id="pago-metodoPago" name="metodoPago" data-cy="metodoPago" label="Metodo Pago" type="select" required>
                <option value="" key="0" />
                {metodoPagos
                  ? metodoPagos.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.nombre}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/pago" replace variant="info">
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

export default PagoUpdate;
