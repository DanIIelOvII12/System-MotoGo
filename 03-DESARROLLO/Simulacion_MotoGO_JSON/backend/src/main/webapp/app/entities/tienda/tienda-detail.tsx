import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat, byteSize } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_LOCAL_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';
import { openFile } from 'app/shared/jhipster/data-utils';

import { getEntity } from './tienda.reducer';

export const TiendaDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const tiendaEntity = useAppSelector(state => state.tienda.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="tiendaDetailsHeading">Tienda</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{tiendaEntity.id}</dd>
          <dt>
            <span id="nomTienda">Nom Tienda</span>
          </dt>
          <dd>{tiendaEntity.nomTienda}</dd>
          <dt>
            <span id="nit">Nit</span>
          </dt>
          <dd>{tiendaEntity.nit}</dd>
          <dt>
            <span id="descripcion">Descripcion</span>
          </dt>
          <dd>{tiendaEntity.descripcion}</dd>
          <dt>
            <span id="logoUrl">Logo Url</span>
          </dt>
          <dd>
            {tiendaEntity.logoUrl ? (
              <div>
                {tiendaEntity.logoUrlContentType ? (
                  <a onClick={() => openFile(tiendaEntity.logoUrl, tiendaEntity.logoUrlContentType, 'image')}>
                    <img src={`data:${tiendaEntity.logoUrlContentType};base64,${tiendaEntity.logoUrl}`} style={{ maxHeight: '30px' }} />
                  </a>
                ) : null}
                <span>
                  {tiendaEntity.logoUrlContentType}, {byteSize(tiendaEntity.logoUrl)}
                </span>
              </div>
            ) : null}
          </dd>
          <dt>
            <span id="telTienda">Tel Tienda</span>
          </dt>
          <dd>{tiendaEntity.telTienda}</dd>
          <dt>
            <span id="correoTienda">Correo Tienda</span>
          </dt>
          <dd>{tiendaEntity.correoTienda}</dd>
          <dt>
            <span id="direccionTienda">Direccion Tienda</span>
          </dt>
          <dd>{tiendaEntity.direccionTienda}</dd>
          <dt>
            <span id="ciudadTienda">Ciudad Tienda</span>
          </dt>
          <dd>{tiendaEntity.ciudadTienda}</dd>
          <dt>
            <span id="departamentoTienda">Departamento Tienda</span>
          </dt>
          <dd>{tiendaEntity.departamentoTienda}</dd>
          <dt>
            <span id="fechaSolicitud">Fecha Solicitud</span>
          </dt>
          <dd>
            {tiendaEntity.fechaSolicitud ? (
              <TextFormat value={tiendaEntity.fechaSolicitud} type="date" format={APP_LOCAL_DATE_FORMAT} />
            ) : null}
          </dd>
          <dt>
            <span id="estado">Estado</span>
          </dt>
          <dd>{tiendaEntity.estado}</dd>
          <dt>Cliente</dt>
          <dd>{tiendaEntity.cliente ? tiendaEntity.cliente.numeroDocumento : ''}</dd>
        </dl>
        <Button as={Link as any} to="/tienda" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/tienda/${tiendaEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default TiendaDetail;
