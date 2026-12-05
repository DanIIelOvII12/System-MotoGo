import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { ValidatedField, ValidatedForm, isNumber } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getMarcaMotos } from 'app/entities/marca-moto/marca-moto.reducer';

import { createEntity, getEntity, reset, updateEntity } from './modelo-moto.reducer';

export const ModeloMotoUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const marcaMotos = useAppSelector(state => state.marcaMoto.entities);
  const modeloMotoEntity = useAppSelector(state => state.modeloMoto.entity);
  const loading = useAppSelector(state => state.modeloMoto.loading);
  const updating = useAppSelector(state => state.modeloMoto.updating);
  const updateSuccess = useAppSelector(state => state.modeloMoto.updateSuccess);

  const handleClose = () => {
    navigate(`/modelo-moto${location.search}`);
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getMarcaMotos({}));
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
    if (values.cilindraje !== undefined && typeof values.cilindraje !== 'number') {
      values.cilindraje = Number(values.cilindraje);
    }

    const entity = {
      ...modeloMotoEntity,
      ...values,
      marcaMoto: marcaMotos.find(it => it.id.toString() === values.marcaMoto?.toString()),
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
          ...modeloMotoEntity,
          marcaMoto: modeloMotoEntity?.marcaMoto?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="motoGoApp.modeloMoto.home.createOrEditLabel" data-cy="ModeloMotoCreateUpdateHeading">
            Crear o editar Modelo Moto
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm mode="all" defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew && <ValidatedField name="id" required readOnly id="modelo-moto-id" label="ID" validate={{ required: true }} />}
              <ValidatedField
                label="Nombre Modelo"
                id="modelo-moto-nombreModelo"
                name="nombreModelo"
                data-cy="nombreModelo"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  maxLength: { value: 100, message: 'Este campo no puede superar más de 100 caracteres.' },
                }}
              />
              <ValidatedField
                label="Cilindraje"
                id="modelo-moto-cilindraje"
                name="cilindraje"
                data-cy="cilindraje"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  validate: v => isNumber(v) || 'Este campo debe ser un número.',
                }}
              />
              <ValidatedField id="modelo-moto-marcaMoto" name="marcaMoto" data-cy="marcaMoto" label="Marca Moto" type="select" required>
                <option value="" key="0" />
                {marcaMotos
                  ? marcaMotos.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.nombre}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/modelo-moto" replace variant="info">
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

export default ModeloMotoUpdate;
