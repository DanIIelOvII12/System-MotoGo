import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat, byteSize } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_LOCAL_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';
import { openFile } from 'app/shared/jhipster/data-utils';

import { getEntity } from './repartidor.reducer';

export const RepartidorDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const repartidorEntity = useAppSelector(state => state.repartidor.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="repartidorDetailsHeading">Repartidor</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{repartidorEntity.id}</dd>
          <dt>
            <span id="numLicencia">Num Licencia</span>
          </dt>
          <dd>{repartidorEntity.numLicencia}</dd>
          <dt>
            <span id="fechaExpedicionLicencia">Fecha Expedicion Licencia</span>
          </dt>
          <dd>
            {repartidorEntity.fechaExpedicionLicencia ? (
              <TextFormat value={repartidorEntity.fechaExpedicionLicencia} type="date" format={APP_LOCAL_DATE_FORMAT} />
            ) : null}
          </dd>
          <dt>
            <span id="fechaVencimientoLicencia">Fecha Vencimiento Licencia</span>
          </dt>
          <dd>
            {repartidorEntity.fechaVencimientoLicencia ? (
              <TextFormat value={repartidorEntity.fechaVencimientoLicencia} type="date" format={APP_LOCAL_DATE_FORMAT} />
            ) : null}
          </dd>
          <dt>
            <span id="licenciaUrl">Licencia Url</span>
          </dt>
          <dd>
            {repartidorEntity.licenciaUrl ? (
              <div>
                {repartidorEntity.licenciaUrlContentType ? (
                  <a onClick={() => openFile(repartidorEntity.licenciaUrl, repartidorEntity.licenciaUrlContentType, 'image')}>
                    <img
                      src={`data:${repartidorEntity.licenciaUrlContentType};base64,${repartidorEntity.licenciaUrl}`}
                      style={{ maxHeight: '30px' }}
                    />
                  </a>
                ) : null}
                <span>
                  {repartidorEntity.licenciaUrlContentType}, {byteSize(repartidorEntity.licenciaUrl)}
                </span>
              </div>
            ) : null}
          </dd>
          <dt>
            <span id="fechaSolicitud">Fecha Solicitud</span>
          </dt>
          <dd>
            {repartidorEntity.fechaSolicitud ? (
              <TextFormat value={repartidorEntity.fechaSolicitud} type="date" format={APP_LOCAL_DATE_FORMAT} />
            ) : null}
          </dd>
          <dt>
            <span id="fechaAprobacion">Fecha Aprobacion</span>
          </dt>
          <dd>
            {repartidorEntity.fechaAprobacion ? (
              <TextFormat value={repartidorEntity.fechaAprobacion} type="date" format={APP_LOCAL_DATE_FORMAT} />
            ) : null}
          </dd>
          <dt>
            <span id="estado">Estado</span>
          </dt>
          <dd>{repartidorEntity.estado}</dd>
          <dt>
            <span id="observacion">Observacion</span>
          </dt>
          <dd>{repartidorEntity.observacion}</dd>
          <dt>Cliente</dt>
          <dd>{repartidorEntity.cliente ? repartidorEntity.cliente.numeroDocumento : ''}</dd>
        </dl>
        <Button as={Link as any} to="/repartidor" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/repartidor/${repartidorEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default RepartidorDetail;
