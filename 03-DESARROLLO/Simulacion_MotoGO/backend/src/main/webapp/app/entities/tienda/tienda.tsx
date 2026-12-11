import React, { useEffect, useState } from 'react';
import { Button, Table } from 'react-bootstrap';
import { JhiItemCount, JhiPagination, TextFormat, byteSize, getPaginationState } from 'react-jhipster';
import { Link, useLocation, useNavigate } from 'react-router';

import { faSort, faSortDown, faSortUp } from '@fortawesome/free-solid-svg-icons';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_LOCAL_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';
import { openFile } from 'app/shared/jhipster/data-utils';
import { overridePaginationStateWithQueryParams } from 'app/shared/util/entity-utils';
import { ASC, DESC, ITEMS_PER_PAGE, SORT } from 'app/shared/util/pagination.constants';

import { getEntities } from './tienda.reducer';

export const Tienda = () => {
  const dispatch = useAppDispatch();

  const pageLocation = useLocation();
  const navigate = useNavigate();

  const [paginationState, setPaginationState] = useState(
    overridePaginationStateWithQueryParams(getPaginationState(pageLocation, ITEMS_PER_PAGE, 'id'), pageLocation.search),
  );

  const tiendaList = useAppSelector(state => state.tienda.entities);
  const loading = useAppSelector(state => state.tienda.loading);
  const totalItems = useAppSelector(state => state.tienda.totalItems);

  const getAllEntities = () => {
    dispatch(
      getEntities({
        page: paginationState.activePage - 1,
        size: paginationState.itemsPerPage,
        sort: `${paginationState.sort},${paginationState.order}`,
      }),
    );
  };

  const sortEntities = () => {
    getAllEntities();
    const endURL = `?page=${paginationState.activePage}&sort=${paginationState.sort},${paginationState.order}`;
    if (pageLocation.search !== endURL) {
      navigate(`${pageLocation.pathname}${endURL}`);
    }
  };

  useEffect(() => {
    sortEntities();
  }, [paginationState.activePage, paginationState.order, paginationState.sort]);

  useEffect(() => {
    const params = new URLSearchParams(pageLocation.search);
    const page = params.get('page');
    const sort = params.get(SORT);
    if (page && sort) {
      const sortSplit = sort.split(',');
      setPaginationState({
        ...paginationState,
        activePage: +page,
        sort: sortSplit[0],
        order: sortSplit[1],
      });
    }
  }, [pageLocation.search]);

  const sort = p => () => {
    setPaginationState({
      ...paginationState,
      order: paginationState.order === ASC ? DESC : ASC,
      sort: p,
    });
  };

  const handlePagination = currentPage =>
    setPaginationState({
      ...paginationState,
      activePage: currentPage,
    });

  const handleSyncList = () => {
    sortEntities();
  };

  const getSortIconByFieldName = (fieldName: string) => {
    const sortFieldName = paginationState.sort;
    const { order } = paginationState;
    if (sortFieldName !== fieldName) {
      return faSort;
    }
    return order === ASC ? faSortUp : faSortDown;
  };

  return (
    <div>
      <h2 id="tienda-heading" data-cy="TiendaHeading">
        Tiendas
        <div className="d-flex justify-content-end">
          <Button className="me-2" variant="info" onClick={handleSyncList} disabled={loading}>
            <FontAwesomeIcon icon="sync" spin={loading} /> Refrescar lista
          </Button>
          <Link to="/tienda/new" className="btn btn-primary jh-create-entity" id="jh-create-entity" data-cy="entityCreateButton">
            <FontAwesomeIcon icon="plus" />
            &nbsp; Crear nuevo Tienda
          </Link>
        </div>
      </h2>
      <div className="table-responsive">
        {tiendaList?.length > 0 ? (
          <Table responsive>
            <thead>
              <tr>
                <th className="hand" onClick={sort('id')}>
                  ID <FontAwesomeIcon icon={getSortIconByFieldName('id')} />
                </th>
                <th className="hand" onClick={sort('nomTienda')}>
                  Nom Tienda <FontAwesomeIcon icon={getSortIconByFieldName('nomTienda')} />
                </th>
                <th className="hand" onClick={sort('nit')}>
                  Nit <FontAwesomeIcon icon={getSortIconByFieldName('nit')} />
                </th>
                <th className="hand" onClick={sort('descripcion')}>
                  Descripcion <FontAwesomeIcon icon={getSortIconByFieldName('descripcion')} />
                </th>
                <th className="hand" onClick={sort('logoUrl')}>
                  Logo Url <FontAwesomeIcon icon={getSortIconByFieldName('logoUrl')} />
                </th>
                <th className="hand" onClick={sort('telTienda')}>
                  Tel Tienda <FontAwesomeIcon icon={getSortIconByFieldName('telTienda')} />
                </th>
                <th className="hand" onClick={sort('correoTienda')}>
                  Correo Tienda <FontAwesomeIcon icon={getSortIconByFieldName('correoTienda')} />
                </th>
                <th className="hand" onClick={sort('direccionTienda')}>
                  Direccion Tienda <FontAwesomeIcon icon={getSortIconByFieldName('direccionTienda')} />
                </th>
                <th className="hand" onClick={sort('ciudadTienda')}>
                  Ciudad Tienda <FontAwesomeIcon icon={getSortIconByFieldName('ciudadTienda')} />
                </th>
                <th className="hand" onClick={sort('departamentoTienda')}>
                  Departamento Tienda <FontAwesomeIcon icon={getSortIconByFieldName('departamentoTienda')} />
                </th>
                <th className="hand" onClick={sort('fechaSolicitud')}>
                  Fecha Solicitud <FontAwesomeIcon icon={getSortIconByFieldName('fechaSolicitud')} />
                </th>
                <th className="hand" onClick={sort('estado')}>
                  Estado <FontAwesomeIcon icon={getSortIconByFieldName('estado')} />
                </th>
                <th>
                  Cliente <FontAwesomeIcon icon="sort" />
                </th>
                <th />
              </tr>
            </thead>
            <tbody>
              {tiendaList.map(tienda => (
                <tr key={`entity-${tienda.id}`} data-cy="entityTable">
                  <td>
                    <Button as={Link as any} to={`/tienda/${tienda.id}`} variant="link" size="sm">
                      {tienda.id}
                    </Button>
                  </td>
                  <td>{tienda.nomTienda}</td>
                  <td>{tienda.nit}</td>
                  <td>{tienda.descripcion}</td>
                  <td>
                    {tienda.logoUrl ? (
                      <div>
                        {tienda.logoUrlContentType ? (
                          <a onClick={() => openFile(tienda.logoUrl, tienda.logoUrlContentType, 'image')}>
                            <img src={`data:${tienda.logoUrlContentType};base64,${tienda.logoUrl}`} style={{ maxHeight: '30px' }} />
                            &nbsp;
                          </a>
                        ) : null}
                        <span>
                          {tienda.logoUrlContentType}, {byteSize(tienda.logoUrl)}
                        </span>
                      </div>
                    ) : null}
                  </td>
                  <td>{tienda.telTienda}</td>
                  <td>{tienda.correoTienda}</td>
                  <td>{tienda.direccionTienda}</td>
                  <td>{tienda.ciudadTienda}</td>
                  <td>{tienda.departamentoTienda}</td>
                  <td>
                    {tienda.fechaSolicitud ? <TextFormat type="date" value={tienda.fechaSolicitud} format={APP_LOCAL_DATE_FORMAT} /> : null}
                  </td>
                  <td>{tienda.estado}</td>
                  <td>{tienda.cliente ? <Link to={`/cliente/${tienda.cliente.id}`}>{tienda.cliente.numeroDocumento}</Link> : ''}</td>
                  <td className="text-end">
                    <div className="btn-group flex-btn-group-container">
                      <Button as={Link as any} to={`/tienda/${tienda.id}`} variant="info" size="sm" data-cy="entityDetailsButton">
                        <FontAwesomeIcon icon="eye" /> <span className="d-none d-md-inline">Vista</span>
                      </Button>
                      <Button
                        as={Link as any}
                        to={`/tienda/${tienda.id}/edit?page=${paginationState.activePage}&sort=${paginationState.sort},${paginationState.order}`}
                        variant="primary"
                        size="sm"
                        data-cy="entityEditButton"
                      >
                        <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
                      </Button>
                      <Button
                        onClick={() =>
                          (globalThis.location.href = `/tienda/${tienda.id}/delete?page=${paginationState.activePage}&sort=${paginationState.sort},${paginationState.order}`)
                        }
                        variant="danger"
                        size="sm"
                        data-cy="entityDeleteButton"
                      >
                        <FontAwesomeIcon icon="trash" /> <span className="d-none d-md-inline">Eliminar</span>
                      </Button>
                    </div>
                  </td>
                </tr>
              ))}
            </tbody>
          </Table>
        ) : (
          !loading && <div className="alert alert-warning">Ningún Tiendas encontrado</div>
        )}
      </div>
      {totalItems ? (
        <div className={tiendaList && tiendaList.length > 0 ? '' : 'd-none'}>
          <div className="justify-content-center d-flex">
            <JhiItemCount page={paginationState.activePage} total={totalItems} itemsPerPage={paginationState.itemsPerPage} />
          </div>
          <div className="justify-content-center d-flex">
            <JhiPagination
              activePage={paginationState.activePage}
              onSelect={handlePagination}
              maxButtons={5}
              itemsPerPage={paginationState.itemsPerPage}
              totalItems={totalItems}
            />
          </div>
        </div>
      ) : (
        ''
      )}
    </div>
  );
};

export default Tienda;
