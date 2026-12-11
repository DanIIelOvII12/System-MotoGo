import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { ValidatedBlobField, ValidatedField, ValidatedForm } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getClientes } from 'app/entities/cliente/cliente.reducer';
import { Estado } from 'app/shared/model/enumerations/estado.model';

import { createEntity, getEntity, reset, updateEntity } from './repartidor.reducer';

export const RepartidorUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const clientes = useAppSelector(state => state.cliente.entities);
  const repartidorEntity = useAppSelector(state => state.repartidor.entity);
  const loading = useAppSelector(state => state.repartidor.loading);
  const updating = useAppSelector(state => state.repartidor.updating);
  const updateSuccess = useAppSelector(state => state.repartidor.updateSuccess);
  const estadoValues = Object.keys(Estado);

  const handleClose = () => {
    navigate(`/repartidor${location.search}`);
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getClientes({}));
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
      ...repartidorEntity,
      ...values,
      cliente: clientes.find(it => it.id.toString() === values.cliente?.toString()),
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
          ...repartidorEntity,
          cliente: repartidorEntity?.cliente?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="motoGoApp.repartidor.home.createOrEditLabel" data-cy="RepartidorCreateUpdateHeading">
            Crear o editar Repartidor
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm mode="all" defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew && <ValidatedField name="id" required readOnly id="repartidor-id" label="ID" validate={{ required: true }} />}
              <ValidatedField
                label="Num Licencia"
                id="repartidor-numLicencia"
                name="numLicencia"
                data-cy="numLicencia"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  maxLength: { value: 30, message: 'Este campo no puede superar más de 30 caracteres.' },
                }}
              />
              <ValidatedField
                label="Fecha Expedicion Licencia"
                id="repartidor-fechaExpedicionLicencia"
                name="fechaExpedicionLicencia"
                data-cy="fechaExpedicionLicencia"
                type="date"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                }}
              />
              <ValidatedField
                label="Fecha Vencimiento Licencia"
                id="repartidor-fechaVencimientoLicencia"
                name="fechaVencimientoLicencia"
                data-cy="fechaVencimientoLicencia"
                type="date"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                }}
              />
              <ValidatedBlobField
                label="Licencia Url"
                id="repartidor-licenciaUrl"
                name="licenciaUrl"
                data-cy="licenciaUrl"
                isImage
                accept="image/*"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                }}
              />
              <ValidatedField
                label="Fecha Solicitud"
                id="repartidor-fechaSolicitud"
                name="fechaSolicitud"
                data-cy="fechaSolicitud"
                type="date"
              />
              <ValidatedField
                label="Fecha Aprobacion"
                id="repartidor-fechaAprobacion"
                name="fechaAprobacion"
                data-cy="fechaAprobacion"
                type="date"
              />
              <ValidatedField label="Estado" id="repartidor-estado" name="estado" data-cy="estado" type="select">
                {estadoValues.map(estado => (
                  <option value={estado} key={estado}>
                    {estado}
                  </option>
                ))}
              </ValidatedField>
              <ValidatedField label="Observacion" id="repartidor-observacion" name="observacion" data-cy="observacion" type="text" />
              <ValidatedField id="repartidor-cliente" name="cliente" data-cy="cliente" label="Cliente" type="select" required>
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
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/repartidor" replace variant="info">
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

export default RepartidorUpdate;
