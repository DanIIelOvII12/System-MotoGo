import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat, byteSize } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_LOCAL_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';
import { openFile } from 'app/shared/jhipster/data-utils';

import { getEntity } from './vehiculo.reducer';

export const VehiculoDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const vehiculoEntity = useAppSelector(state => state.vehiculo.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="vehiculoDetailsHeading">Vehiculo</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{vehiculoEntity.id}</dd>
          <dt>
            <span id="placa">Placa</span>
          </dt>
          <dd>{vehiculoEntity.placa}</dd>
          <dt>
            <span id="marca">Marca</span>
          </dt>
          <dd>{vehiculoEntity.marca}</dd>
          <dt>
            <span id="modelo">Modelo</span>
          </dt>
          <dd>{vehiculoEntity.modelo}</dd>
          <dt>
            <span id="color">Color</span>
          </dt>
          <dd>{vehiculoEntity.color}</dd>
          <dt>
            <span id="anio">Anio</span>
          </dt>
          <dd>{vehiculoEntity.anio}</dd>
          <dt>
            <span id="tarjetaPropiedadUrl">Tarjeta Propiedad Url</span>
          </dt>
          <dd>
            {vehiculoEntity.tarjetaPropiedadUrl ? (
              <div>
                {vehiculoEntity.tarjetaPropiedadUrlContentType ? (
                  <a onClick={() => openFile(vehiculoEntity.tarjetaPropiedadUrl, vehiculoEntity.tarjetaPropiedadUrlContentType, 'image')}>
                    <img
                      src={`data:${vehiculoEntity.tarjetaPropiedadUrlContentType};base64,${vehiculoEntity.tarjetaPropiedadUrl}`}
                      style={{ maxHeight: '30px' }}
                    />
                  </a>
                ) : null}
                <span>
                  {vehiculoEntity.tarjetaPropiedadUrlContentType}, {byteSize(vehiculoEntity.tarjetaPropiedadUrl)}
                </span>
              </div>
            ) : null}
          </dd>
          <dt>
            <span id="soatVencimiento">Soat Vencimiento</span>
          </dt>
          <dd>
            {vehiculoEntity.soatVencimiento ? (
              <TextFormat value={vehiculoEntity.soatVencimiento} type="date" format={APP_LOCAL_DATE_FORMAT} />
            ) : null}
          </dd>
          <dt>
            <span id="mecanicoVencimiento">Mecanico Vencimiento</span>
          </dt>
          <dd>
            {vehiculoEntity.mecanicoVencimiento ? (
              <TextFormat value={vehiculoEntity.mecanicoVencimiento} type="date" format={APP_LOCAL_DATE_FORMAT} />
            ) : null}
          </dd>
          <dt>
            <span id="activo">Activo</span>
          </dt>
          <dd>{vehiculoEntity.activo ? 'true' : 'false'}</dd>
          <dt>
            <span id="fechaRegistro">Fecha Registro</span>
          </dt>
          <dd>
            {vehiculoEntity.fechaRegistro ? (
              <TextFormat value={vehiculoEntity.fechaRegistro} type="date" format={APP_LOCAL_DATE_FORMAT} />
            ) : null}
          </dd>
          <dt>Repartidor</dt>
          <dd>{vehiculoEntity.repartidor ? vehiculoEntity.repartidor.numLicencia : ''}</dd>
          <dt>Tipo Vehiculo</dt>
          <dd>{vehiculoEntity.tipoVehiculo ? vehiculoEntity.tipoVehiculo.nomVehiculo : ''}</dd>
        </dl>
        <Button as={Link as any} to="/vehiculo" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/vehiculo/${vehiculoEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default VehiculoDetail;
