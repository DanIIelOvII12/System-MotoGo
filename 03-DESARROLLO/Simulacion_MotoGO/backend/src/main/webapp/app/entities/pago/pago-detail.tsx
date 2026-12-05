import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_LOCAL_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './pago.reducer';

export const PagoDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const pagoEntity = useAppSelector(state => state.pago.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="pagoDetailsHeading">Pago</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{pagoEntity.id}</dd>
          <dt>
            <span id="referenciaPago">Referencia Pago</span>
          </dt>
          <dd>{pagoEntity.referenciaPago}</dd>
          <dt>
            <span id="valorPagado">Valor Pagado</span>
          </dt>
          <dd>{pagoEntity.valorPagado}</dd>
          <dt>
            <span id="fechaPago">Fecha Pago</span>
          </dt>
          <dd>{pagoEntity.fechaPago ? <TextFormat value={pagoEntity.fechaPago} type="date" format={APP_LOCAL_DATE_FORMAT} /> : null}</dd>
          <dt>
            <span id="estadoPago">Estado Pago</span>
          </dt>
          <dd>{pagoEntity.estadoPago}</dd>
          <dt>
            <span id="observaciones">Observaciones</span>
          </dt>
          <dd>{pagoEntity.observaciones}</dd>
          <dt>Pedido</dt>
          <dd>{pagoEntity.pedido ? pagoEntity.pedido.estado : ''}</dd>
          <dt>Metodo Pago</dt>
          <dd>{pagoEntity.metodoPago ? pagoEntity.metodoPago.nombre : ''}</dd>
        </dl>
        <Button as={Link as any} to="/pago" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/pago/${pagoEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default PagoDetail;
