import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { byteSize } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { openFile } from 'app/shared/jhipster/data-utils';

import { getEntity } from './cliente.reducer';

export const ClienteDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const clienteEntity = useAppSelector(state => state.cliente.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="clienteDetailsHeading">Cliente</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{clienteEntity.id}</dd>
          <dt>
            <span id="numeroDocumento">Numero Documento</span>
          </dt>
          <dd>{clienteEntity.numeroDocumento}</dd>
          <dt>
            <span id="nombres">Nombres</span>
          </dt>
          <dd>{clienteEntity.nombres}</dd>
          <dt>
            <span id="apellidos">Apellidos</span>
          </dt>
          <dd>{clienteEntity.apellidos}</dd>
          <dt>
            <span id="telefono">Telefono</span>
          </dt>
          <dd>{clienteEntity.telefono}</dd>
          <dt>
            <span id="fotoPerfil">Foto Perfil</span>
          </dt>
          <dd>
            {clienteEntity.fotoPerfil ? (
              <div>
                {clienteEntity.fotoPerfilContentType ? (
                  <a onClick={() => openFile(clienteEntity.fotoPerfil, clienteEntity.fotoPerfilContentType, 'image')}>
                    <img
                      src={`data:${clienteEntity.fotoPerfilContentType};base64,${clienteEntity.fotoPerfil}`}
                      style={{ maxHeight: '30px' }}
                    />
                  </a>
                ) : null}
                <span>
                  {clienteEntity.fotoPerfilContentType}, {byteSize(clienteEntity.fotoPerfil)}
                </span>
              </div>
            ) : null}
          </dd>
          <dt>
            <span id="activo">Activo</span>
          </dt>
          <dd>{clienteEntity.activo ? 'true' : 'false'}</dd>
          <dt>User</dt>
          <dd>{clienteEntity.user ? clienteEntity.user.login : ''}</dd>
          <dt>Tipo Documento</dt>
          <dd>{clienteEntity.tipoDocumento ? clienteEntity.tipoDocumento.nombre : ''}</dd>
        </dl>
        <Button as={Link as any} to="/cliente" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/cliente/${clienteEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default ClienteDetail;
