import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { ValidatedBlobField, ValidatedField, ValidatedForm } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getRepartidors } from 'app/entities/repartidor/repartidor.reducer';
import { getEntities as getTipoVehiculos } from 'app/entities/tipo-vehiculo/tipo-vehiculo.reducer';

import { createEntity, getEntity, reset, updateEntity } from './vehiculo.reducer';

export const VehiculoUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const repartidors = useAppSelector(state => state.repartidor.entities);
  const tipoVehiculos = useAppSelector(state => state.tipoVehiculo.entities);
  const vehiculoEntity = useAppSelector(state => state.vehiculo.entity);
  const loading = useAppSelector(state => state.vehiculo.loading);
  const updating = useAppSelector(state => state.vehiculo.updating);
  const updateSuccess = useAppSelector(state => state.vehiculo.updateSuccess);

  const handleClose = () => {
    navigate(`/vehiculo${location.search}`);
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getRepartidors({}));
    dispatch(getTipoVehiculos({}));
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
    if (values.anio !== undefined && typeof values.anio !== 'number') {
      values.anio = Number(values.anio);
    }

    const entity = {
      ...vehiculoEntity,
      ...values,
      repartidor: repartidors.find(it => it.id.toString() === values.repartidor?.toString()),
      tipoVehiculo: tipoVehiculos.find(it => it.id.toString() === values.tipoVehiculo?.toString()),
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
          ...vehiculoEntity,
          repartidor: vehiculoEntity?.repartidor?.id,
          tipoVehiculo: vehiculoEntity?.tipoVehiculo?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="motoGoApp.vehiculo.home.createOrEditLabel" data-cy="VehiculoCreateUpdateHeading">
            Crear o editar Vehiculo
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm mode="all" defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew && <ValidatedField name="id" required readOnly id="vehiculo-id" label="ID" validate={{ required: true }} />}
              <ValidatedField
                label="Placa"
                id="vehiculo-placa"
                name="placa"
                data-cy="placa"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  maxLength: { value: 100, message: 'Este campo no puede superar más de 100 caracteres.' },
                }}
              />
              <ValidatedField
                label="Marca"
                id="vehiculo-marca"
                name="marca"
                data-cy="marca"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  maxLength: { value: 50, message: 'Este campo no puede superar más de 50 caracteres.' },
                }}
              />
              <ValidatedField
                label="Modelo"
                id="vehiculo-modelo"
                name="modelo"
                data-cy="modelo"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  maxLength: { value: 50, message: 'Este campo no puede superar más de 50 caracteres.' },
                }}
              />
              <ValidatedField
                label="Color"
                id="vehiculo-color"
                name="color"
                data-cy="color"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  maxLength: { value: 30, message: 'Este campo no puede superar más de 30 caracteres.' },
                }}
              />
              <ValidatedField label="Anio" id="vehiculo-anio" name="anio" data-cy="anio" type="text" />
              <ValidatedBlobField
                label="Tarjeta Propiedad Url"
                id="vehiculo-tarjetaPropiedadUrl"
                name="tarjetaPropiedadUrl"
                data-cy="tarjetaPropiedadUrl"
                isImage
                accept="image/*"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                }}
              />
              <ValidatedField
                label="Soat Vencimiento"
                id="vehiculo-soatVencimiento"
                name="soatVencimiento"
                data-cy="soatVencimiento"
                type="date"
              />
              <ValidatedField
                label="Mecanico Vencimiento"
                id="vehiculo-mecanicoVencimiento"
                name="mecanicoVencimiento"
                data-cy="mecanicoVencimiento"
                type="date"
              />
              <ValidatedField label="Activo" id="vehiculo-activo" name="activo" data-cy="activo" check type="checkbox" />
              <ValidatedField label="Fecha Registro" id="vehiculo-fechaRegistro" name="fechaRegistro" data-cy="fechaRegistro" type="date" />
              <ValidatedField id="vehiculo-repartidor" name="repartidor" data-cy="repartidor" label="Repartidor" type="select" required>
                <option value="" key="0" />
                {repartidors
                  ? repartidors.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.numLicencia}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <ValidatedField
                id="vehiculo-tipoVehiculo"
                name="tipoVehiculo"
                data-cy="tipoVehiculo"
                label="Tipo Vehiculo"
                type="select"
                required
              >
                <option value="" key="0" />
                {tipoVehiculos
                  ? tipoVehiculos.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.nomVehiculo}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/vehiculo" replace variant="info">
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

export default VehiculoUpdate;
