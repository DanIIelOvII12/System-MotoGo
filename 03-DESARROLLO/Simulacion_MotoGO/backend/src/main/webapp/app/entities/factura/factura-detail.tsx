import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat, byteSize } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_LOCAL_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';
import { openFile } from 'app/shared/jhipster/data-utils';

import { getEntity } from './factura.reducer';

export const FacturaDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const facturaEntity = useAppSelector(state => state.factura.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="facturaDetailsHeading">Factura</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{facturaEntity.id}</dd>
          <dt>
            <span id="numFactura">Num Factura</span>
          </dt>
          <dd>{facturaEntity.numFactura}</dd>
          <dt>
            <span id="fechaEmision">Fecha Emision</span>
          </dt>
          <dd>
            {facturaEntity.fechaEmision ? (
              <TextFormat value={facturaEntity.fechaEmision} type="date" format={APP_LOCAL_DATE_FORMAT} />
            ) : null}
          </dd>
          <dt>
            <span id="subtotal">Subtotal</span>
          </dt>
          <dd>{facturaEntity.subtotal}</dd>
          <dt>
            <span id="impuestos">Impuestos</span>
          </dt>
          <dd>{facturaEntity.impuestos}</dd>
          <dt>
            <span id="costoEnvio">Costo Envio</span>
          </dt>
          <dd>{facturaEntity.costoEnvio}</dd>
          <dt>
            <span id="total">Total</span>
          </dt>
          <dd>{facturaEntity.total}</dd>
          <dt>
            <span id="urlPdf">Url Pdf</span>
          </dt>
          <dd>
            {facturaEntity.urlPdf ? (
              <div>
                {facturaEntity.urlPdfContentType ? (
                  <a onClick={() => openFile(facturaEntity.urlPdf, facturaEntity.urlPdfContentType, 'image')}>
                    <img src={`data:${facturaEntity.urlPdfContentType};base64,${facturaEntity.urlPdf}`} style={{ maxHeight: '30px' }} />
                  </a>
                ) : null}
                <span>
                  {facturaEntity.urlPdfContentType}, {byteSize(facturaEntity.urlPdf)}
                </span>
              </div>
            ) : null}
          </dd>
          <dt>Pedido</dt>
          <dd>{facturaEntity.pedido ? facturaEntity.pedido.estado : ''}</dd>
        </dl>
        <Button as={Link as any} to="/factura" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/factura/${facturaEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default FacturaDetail;
