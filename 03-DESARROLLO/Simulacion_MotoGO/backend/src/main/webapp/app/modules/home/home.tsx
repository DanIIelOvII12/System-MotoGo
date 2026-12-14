import './home.scss';

import React, { useMemo, useState } from 'react';
import { Alert, Badge, Button, Col, Container, Form, Row } from 'react-bootstrap';
import { Link } from 'react-router';

import { useAppSelector } from 'app/config/store';

interface RepuestoItem {
  id: number;
  nombre: string;
  categoria: string;
  compatibilidad: string;
  precioNumero: number;
  stock: number;
  estado: 'disponible' | 'bajo stock' | 'agotado';
  imagen: string;
}

interface SolicitudRepartidor {
  id: string;
  tipoServicio: string;
  zona: string;
  detalle: string;
  pago: string;
  distancia: string;
  estado: 'Disponible' | 'Urgente' | 'Programado';
}

const REPUESTOS_INICIALES: RepuestoItem[] = [
  {
    id: 1,
    nombre: 'Kit de Arrastre Reforzado 428H',
    categoria: 'Motor y Transmisión',
    compatibilidad: 'DR 150, NKD 125, Pulsar NS 160',
    precioNumero: 145000,
    stock: 18,
    estado: 'disponible',
    imagen: '/content/images/user.png',
  },
  {
    id: 2,
    nombre: 'Pastillas de Freno Delanteras',
    categoria: 'Frenos y Suspensión',
    compatibilidad: 'Yamaha R15, Honda CB, Suzuki GN',
    precioNumero: 45000,
    stock: 20,
    estado: 'disponible',
    imagen: '/content/images/user1.png',
  },
  {
    id: 3,
    nombre: 'Batería Sellada 12V 7Ah',
    categoria: 'Eléctrico e Iluminación',
    compatibilidad: 'Motos urbanas 125cc - 200cc',
    precioNumero: 165000,
    stock: 12,
    estado: 'disponible',
    imagen: '/content/images/user2.png',
  },
  {
    id: 4,
    nombre: 'Kit de Emergencia en Carretera',
    categoria: 'Kits y Accesorios',
    compatibilidad: 'Universal todas las motos',
    precioNumero: 89000,
    stock: 25,
    estado: 'disponible',
    imagen: '/content/images/user3.png',
  },
  {
    id: 5,
    nombre: 'Disco de Freno Delantero Ventilado',
    categoria: 'Frenos y Suspensión',
    compatibilidad: 'DR 150, Apache 200, FZ 25',
    precioNumero: 120000,
    stock: 6,
    estado: 'bajo stock',
    imagen: '/content/images/user4.png',
  },
  {
    id: 6,
    nombre: 'Filtro de Aceite Original',
    categoria: 'Motor y Transmisión',
    compatibilidad: 'Yamaha FZ, Honda CB, Suzuki GN',
    precioNumero: 35000,
    stock: 15,
    estado: 'disponible',
    imagen: '/content/images/user5.png',
  },
  {
    id: 7,
    nombre: 'Guaya de Clutch Reforzada',
    categoria: 'Motor y Transmisión',
    compatibilidad: 'NKD 125, Boxer CT100, DR 150',
    precioNumero: 28000,
    stock: 30,
    estado: 'disponible',
    imagen: '/content/images/user6.png',
  },
  {
    id: 8,
    nombre: 'Bombillo LED Farola Alta Potencia',
    categoria: 'Eléctrico e Iluminación',
    compatibilidad: 'H4 / HS1 Motos Bogotá',
    precioNumero: 72000,
    stock: 9,
    estado: 'disponible',
    imagen: '/content/images/user7.png',
  },
];

const SERVICIOS_REPARTIDOR: SolicitudRepartidor[] = [
  {
    id: '#MG-2041',
    tipoServicio: 'Entrega Express Moto',
    zona: 'Suba -> Engativá · Bogotá',
    detalle: 'Kit de arrastre 428H + guaya de clutch',
    pago: '$14.500',
    distancia: '6.8 km',
    estado: 'Urgente',
  },
  {
    id: '#MG-2044',
    tipoServicio: 'Recolección en Tienda',
    zona: '7 de Agosto -> Chapinero · Bogotá',
    detalle: '2 pastillas de freno + 1 filtro de aceite original',
    pago: '$11.200',
    distancia: '4.1 km',
    estado: 'Disponible',
  },
  {
    id: '#MG-2049',
    tipoServicio: 'Auxilio / Kit de Emergencia',
    zona: 'Kennedy -> Fontibón · Bogotá',
    detalle: 'Kit de emergencia en carretera + batería 12V',
    pago: '$16.800',
    distancia: '8.4 km',
    estado: 'Urgente',
  },
  {
    id: '#MG-2052',
    tipoServicio: 'Entrega Mismo Día',
    zona: 'Barrios Unidos -> Teusaquillo · Bogotá',
    detalle: 'Disco de freno delantero ventilado',
    pago: '$10.500',
    distancia: '3.9 km',
    estado: 'Disponible',
  },
  {
    id: '#MG-2057',
    tipoServicio: 'Ruta Programada Taller',
    zona: 'Puente Aranda -> Antonio Nariño · Bogotá',
    detalle: '3 kits de arrastre + bombillo LED farola',
    pago: '$19.000',
    distancia: '9.2 km',
    estado: 'Programado',
  },
  {
    id: '#MG-2061',
    tipoServicio: 'Entrega Express Moto',
    zona: 'Usaquén -> Suba · Bogotá',
    detalle: 'Batería sellada 12V 7Ah',
    pago: '$13.000',
    distancia: '5.5 km',
    estado: 'Disponible',
  },
];

const formatCOP = (valor: number) =>
  new Intl.NumberFormat('es-CO', {
    style: 'currency',
    currency: 'COP',
    maximumFractionDigits: 0,
  }).format(valor);

export const Home = () => {
  const account = useAppSelector(state => state.authentication.account);
  const authorities = account?.authorities ?? [];

  const isTienda = authorities.includes('ROLE_TIENDA');
  const isRepartidor = authorities.includes('ROLE_REPARTIDOR');
  const isAdmin = authorities.includes('ROLE_ADMIN');

  const [repuestos, setRepuestos] = useState<RepuestoItem[]>(REPUESTOS_INICIALES);
  const [tabTienda, setTabTienda] = useState<'productos' | 'info' | 'pedidos'>('productos');
  const [mostrarFormAgregar, setMostrarFormAgregar] = useState(false);
  const [editandoId, setEditandoId] = useState<number | null>(null);
  const [precioEdicion, setPrecioEdicion] = useState('');
  const [stockEdicion, setStockEdicion] = useState('');

  /* Campos para agregar producto desde la tienda */
  const [nuevoNombre, setNuevoNombre] = useState('');
  const [nuevaCategoria, setNuevaCategoria] = useState('Motor y Transmisión');
  const [nuevaCompatibilidad, setNuevaCompatibilidad] = useState('');
  const [nuevoPrecio, setNuevoPrecio] = useState('');
  const [nuevoStock, setNuevoStock] = useState('10');
  const [nuevaImagen, setNuevaImagen] = useState('/content/images/user.png');
  const [alertaTienda, setAlertaTienda] = useState<string | null>(null);

  /* Estado para repartidor */
  const [filtroServicio, setFiltroServicio] = useState<'Todos' | 'Urgente' | 'Disponible' | 'Programado'>('Todos');
  const [serviciosTomados, setServiciosTomados] = useState<string[]>([]);

  /* Estado para catálogo de usuario / admin */
  const [busquedaRepuesto, setBusquedaRepuesto] = useState('');
  const [categoriaFiltro, setCategoriaFiltro] = useState('Todas');

  const valorInventario = useMemo(
    () => repuestos.reduce((acc, item) => acc + item.precioNumero * item.stock, 0),
    [repuestos],
  );

  const handleAgregarProducto = (e: React.FormEvent) => {
    e.preventDefault();
    const precioNum = Number(nuevoPrecio.replace(/[^0-9]/g, ''));
    const stockNum = Number(nuevoStock);

    if (!nuevoNombre.trim() || !precioNum || stockNum < 0) {
      return;
    }

    const creado: RepuestoItem = {
      id: Date.now(),
      nombre: nuevoNombre.trim(),
      categoria: nuevaCategoria,
      compatibilidad: nuevaCompatibilidad.trim() || 'Multimarca Bogotá',
      precioNumero: precioNum,
      stock: stockNum,
      estado: stockNum === 0 ? 'agotado' : stockNum <= 8 ? 'bajo stock' : 'disponible',
      imagen: nuevaImagen,
    };

    setRepuestos(prev => [creado, ...prev]);
    setNuevoNombre('');
    setNuevaCompatibilidad('');
    setNuevoPrecio('');
    setNuevoStock('10');
    setMostrarFormAgregar(false);
    setAlertaTienda(`Producto "${creado.nombre}" agregado al catálogo de la tienda.`);
  };

  const iniciarEdicion = (item: RepuestoItem) => {
    setEditandoId(item.id);
    setPrecioEdicion(String(item.precioNumero));
    setStockEdicion(String(item.stock));
  };

  const guardarEdicion = (id: number) => {
    const precioNum = Number(precioEdicion.replace(/[^0-9]/g, ''));
    const stockNum = Number(stockEdicion);

    if (!precioNum || stockNum < 0) {
      return;
    }

    setRepuestos(prev =>
      prev.map(item =>
        item.id === id
          ? {
            ...item,
            precioNumero: precioNum,
            stock: stockNum,
            estado: stockNum === 0 ? 'agotado' : stockNum <= 8 ? 'bajo stock' : 'disponible',
          }
          : item,
      ),
    );
    setEditandoId(null);
    setAlertaTienda('Precio y stock actualizados correctamente.');
  };

  const eliminarProducto = (id: number) => {
    setRepuestos(prev => prev.filter(item => item.id !== id));
    setAlertaTienda('Producto eliminado del inventario.');
  };

  const handleTomarServicio = (idServicio: string) => {
    setServiciosTomados(prev => (prev.includes(idServicio) ? prev : [...prev, idServicio]));
  };

  /* 1. PANEL DE TIENDA */
  if (isTienda) {
    return (
      <div className="motogo-home py-4 py-md-5">
        <Container>
          <div className="store-topbar d-flex flex-wrap justify-content-between align-items-center gap-3 pb-3 mb-4">
            <div className="d-flex align-items-center gap-3">
              <span className="store-brand-wordmark">MOTOGO</span>
              <h1 className="store-panel-heading mb-0">Panel de Tienda</h1>
            </div>

            <div className="d-flex align-items-center gap-3">
              <span className="store-shop-name">Repuestos del Norte · {account?.login}</span>
            </div>
          </div>

          {alertaTienda && (
            <Alert variant="dark" className="store-alert mb-4" onClose={() => setAlertaTienda(null)} dismissible>
              {alertaTienda}
            </Alert>
          )}

          <Row className="g-3 mb-4">
            <Col md={4}>
              <div className="store-kpi-card">
                <div className="d-flex justify-content-between align-items-center">
                  <span className="kpi-label">Total Productos</span>
                  <span className="kpi-tag">INVENTARIO</span>
                </div>
                <div className="kpi-value mt-3">{repuestos.length}</div>
              </div>
            </Col>

            <Col md={4}>
              <div className="store-kpi-card">
                <div className="d-flex justify-content-between align-items-center">
                  <span className="kpi-label">Valor Inventario</span>
                  <span className="kpi-tag">COP</span>
                </div>
                <div className="kpi-value mt-3">{formatCOP(valorInventario)}</div>
              </div>
            </Col>

            <Col md={4}>
              <div className="store-kpi-card">
                <div className="d-flex justify-content-between align-items-center">
                  <span className="kpi-label">Estado Tienda</span>
                  <span className="kpi-tag">BOGOTÁ</span>
                </div>
                <div className="mt-3">
                  <span className="store-status-pill">activa</span>
                </div>
              </div>
            </Col>
          </Row>

          <div className="store-tabs-bar d-inline-flex flex-wrap gap-2 mb-4">
            <button
              type="button"
              className={`store-tab-btn ${tabTienda === 'productos' ? 'is-active' : ''}`}
              onClick={() => setTabTienda('productos')}
            >
              Productos
            </button>
            <button
              type="button"
              className={`store-tab-btn ${tabTienda === 'info' ? 'is-active' : ''}`}
              onClick={() => setTabTienda('info')}
            >
              Información de Tienda
            </button>
            <button
              type="button"
              className={`store-tab-btn ${tabTienda === 'pedidos' ? 'is-active' : ''}`}
              onClick={() => setTabTienda('pedidos')}
            >
              Pedidos
            </button>
          </div>

          {tabTienda === 'productos' && (
            <div className="store-inventory-box">
              <div className="d-flex flex-wrap justify-content-between align-items-center gap-3 mb-4">
                <div>
                  <h2 className="store-box-title mb-1">Gestión de Productos</h2>
                  <p className="store-box-subtitle mb-0">Administra tu catálogo de repuestos</p>
                </div>

                <Button
                  type="button"
                  className="motogo-btn-primary"
                  onClick={() => setMostrarFormAgregar(prev => !prev)}
                >
                  {mostrarFormAgregar ? 'Cerrar Formulario' : '+ Agregar Producto'}
                </Button>
              </div>

              {mostrarFormAgregar && (
                <Form onSubmit={handleAgregarProducto} className="store-create-form mb-4">
                  <Row className="g-3">
                    <Col md={4}>
                      <Form.Label className="motogo-label">Producto</Form.Label>
                      <Form.Control
                        type="text"
                        placeholder="Ej. Kit de arrastre 428H"
                        value={nuevoNombre}
                        onChange={e => setNuevoNombre(e.target.value)}
                        className="motogo-input"
                        required
                      />
                    </Col>
                    <Col md={4}>
                      <Form.Label className="motogo-label">Compatibilidad</Form.Label>
                      <Form.Control
                        type="text"
                        placeholder="Ej. DR 150, NKD 125"
                        value={nuevaCompatibilidad}
                        onChange={e => setNuevaCompatibilidad(e.target.value)}
                        className="motogo-input"
                      />
                    </Col>
                    <Col md={4}>
                      <Form.Label className="motogo-label">Categoría</Form.Label>
                      <Form.Select
                        value={nuevaCategoria}
                        onChange={e => setNuevaCategoria(e.target.value)}
                        className="motogo-input"
                      >
                        <option value="Motor y Transmisión">Motor y Transmisión</option>
                        <option value="Frenos y Suspensión">Frenos y Suspensión</option>
                        <option value="Eléctrico e Iluminación">Eléctrico e Iluminación</option>
                        <option value="Kits y Accesorios">Kits y Accesorios</option>
                      </Form.Select>
                    </Col>
                    <Col sm={4}>
                      <Form.Label className="motogo-label">Precio (COP)</Form.Label>
                      <Form.Control
                        type="number"
                        min="100"
                        placeholder="45000"
                        value={nuevoPrecio}
                        onChange={e => setNuevoPrecio(e.target.value)}
                        className="motogo-input"
                        required
                      />
                    </Col>
                    <Col sm={4}>
                      <Form.Label className="motogo-label">Stock</Form.Label>
                      <Form.Control
                        type="number"
                        min="0"
                        value={nuevoStock}
                        onChange={e => setNuevoStock(e.target.value)}
                        className="motogo-input"
                        required
                      />
                    </Col>
                    <Col sm={4}>
                      <Form.Label className="motogo-label">Imagen</Form.Label>
                      <Form.Select
                        value={nuevaImagen}
                        onChange={e => setNuevaImagen(e.target.value)}
                        className="motogo-input"
                      >
                        <option value="/content/images/user.png">user.png</option>
                        <option value="/content/images/user1.png">user1.png</option>
                        <option value="/content/images/user2.png">user2.png</option>
                        <option value="/content/images/user3.png">user3.png</option>
                      </Form.Select>
                    </Col>
                  </Row>
                  <div className="mt-3 d-flex justify-content-end">
                    <Button type="submit" className="motogo-btn-primary">
                      Guardar Producto
                    </Button>
                  </div>
                </Form>
              )}

              <div className="table-responsive">
                <table className="table store-table align-middle mb-0">
                  <thead>
                  <tr>
                    <th>Producto</th>
                    <th>Precio</th>
                    <th>Stock</th>
                    <th>Compatibilidad</th>
                    <th>Estado</th>
                    <th className="text-end">Acciones</th>
                  </tr>
                  </thead>
                  <tbody>
                  {repuestos.map(item => {
                    const estaEditando = editandoId === item.id;
                    return (
                      <tr key={item.id}>
                        <td className="fw-semibold text-white">{item.nombre}</td>
                        <td>
                          {estaEditando ? (
                            <Form.Control
                              type="number"
                              value={precioEdicion}
                              onChange={e => setPrecioEdicion(e.target.value)}
                              className="motogo-input store-inline-input"
                            />
                          ) : (
                            formatCOP(item.precioNumero)
                          )}
                        </td>
                        <td>
                          {estaEditando ? (
                            <Form.Control
                              type="number"
                              min="0"
                              value={stockEdicion}
                              onChange={e => setStockEdicion(e.target.value)}
                              className="motogo-input store-inline-input"
                            />
                          ) : (
                            <span className="stock-pill">{item.stock} unidades</span>
                          )}
                        </td>
                        <td className="store-compat-text">{item.compatibilidad}</td>
                        <td>
                          <span className={`estado-pill is-${item.estado.replace(/\s+/g, '-')}`}>{item.estado}</span>
                        </td>
                        <td className="text-end">
                          <div className="d-inline-flex gap-2">
                            {estaEditando ? (
                              <Button
                                size="sm"
                                className="motogo-btn-primary py-1 px-2"
                                onClick={() => guardarEdicion(item.id)}
                              >
                                Guardar
                              </Button>
                            ) : (
                              <Button
                                size="sm"
                                variant="outline-secondary"
                                className="store-action-btn"
                                onClick={() => iniciarEdicion(item)}
                              >
                                Editar
                              </Button>
                            )}
                            <Button
                              size="sm"
                              variant="outline-danger"
                              className="store-action-btn store-delete-btn"
                              onClick={() => eliminarProducto(item.id)}
                            >
                              Eliminar
                            </Button>
                          </div>
                        </td>
                      </tr>
                    );
                  })}
                  </tbody>
                </table>
              </div>
            </div>
          )}

          {tabTienda === 'info' && (
            <div className="store-inventory-box">
              <h2 className="store-box-title mb-2">Información de Tienda</h2>
              <p className="store-box-subtitle mb-0">
                Repuestos del Norte · Sede Bogotá · Cuenta activa: <strong>{account?.login}</strong> · Entregas locales habilitadas.
              </p>
            </div>
          )}

          {tabTienda === 'pedidos' && (
            <div className="store-inventory-box">
              <h2 className="store-box-title mb-2">Pedidos de la Tienda</h2>
              <p className="store-box-subtitle mb-0">
                Pedidos activos listos para despacho con repartidores en Bogotá.
              </p>
            </div>
          )}
        </Container>
      </div>
    );
  }

  /* 2. PANEL REPARTIDOR: más servicios y solicitudes de entrega */
  if (isRepartidor) {
    const serviciosFiltrados =
      filtroServicio === 'Todos'
        ? SERVICIOS_REPARTIDOR
        : SERVICIOS_REPARTIDOR.filter(s => s.estado === filtroServicio);

    return (
      <div className="motogo-home py-5">
        <Container>
          <div className="d-flex flex-wrap justify-content-between align-items-center gap-3 mb-4">
            <div>
              <span className="motogo-badge">PANEL REPARTIDOR · BOGOTÁ</span>
              <h1 className="motogo-role-title mt-2">SOLICITUDES Y SERVICIOS</h1>
              <p className="motogo-section-subtitle mb-0">
                Servicios activos de entrega express, recolección y kits de emergencia en Bogotá.
              </p>
            </div>
            <Badge bg="danger" className="px-3 py-2">
              {account?.login}
            </Badge>
          </div>

          <div className="d-flex flex-wrap gap-2 mb-4">
            {(['Todos', 'Urgente', 'Disponible', 'Programado'] as const).map(estado => (
              <button
                key={estado}
                type="button"
                className={`store-tab-btn ${filtroServicio === estado ? 'is-active' : ''}`}
                onClick={() => setFiltroServicio(estado)}
              >
                {estado}
              </button>
            ))}
          </div>

          <Row className="g-4">
            {serviciosFiltrados.map(servicio => {
              const tomado = serviciosTomados.includes(servicio.id);
              return (
                <Col md={6} key={servicio.id}>
                  <div className="motogo-role-card d-flex flex-column justify-content-between gap-3">
                    <div>
                      <div className="d-flex justify-content-between align-items-center mb-2">
                        <span className="row-price">
                          {servicio.id} · {servicio.tipoServicio}
                        </span>
                        <span className="row-meta">{servicio.distancia}</span>
                      </div>
                      <h2 className="role-card-heading mb-1">{servicio.zona}</h2>
                      <p className="motogo-section-subtitle mb-2">{servicio.detalle}</p>
                      <span className="row-meta">Estado: {tomado ? 'Tomado por ti' : servicio.estado}</span>
                    </div>

                    <div className="d-flex justify-content-between align-items-center pt-3 border-top border-secondary border-opacity-25">
                      <span className="fw-bold text-white fs-5">{servicio.pago}</span>
                      <Button
                        type="button"
                        onClick={() => handleTomarServicio(servicio.id)}
                        className={tomado ? 'motogo-btn-secondary' : 'motogo-btn-primary'}
                        disabled={tomado}
                      >
                        {tomado ? 'SERVICIO ASIGNADO' : 'TOMAR SERVICIO'}
                      </Button>
                    </div>
                  </div>
                </Col>
              );
            })}
          </Row>
        </Container>
      </div>
    );
  }

  /* 3. INICIO COMPLETO cuando NO ha iniciado sesión */
  if (!account?.login) {
    return (
      <div className="motogo-home">
        <Container className="py-5">
          <Row className="align-items-center g-5">
            <Col lg={7}>
              <span className="motogo-badge">MARKETPLACE DE MOTOS · BOGOTÁ, COLOMBIA</span>
              <h1 className="motogo-hero-title mt-3">
                REPUESTOS <span>DE MOTOS</span>
              </h1>
              <p className="motogo-hero-subtitle mt-3">
                Originales y Genéricos con <strong>ENTREGA RÁPIDA</strong>
              </p>

              <div className="mt-4 d-flex flex-wrap gap-3 align-items-center">
                <Button as={Link as any} to="/login" className="motogo-btn-primary">
                  VER CATÁLOGO
                </Button>
                <Button as={Link as any} to="/account/register" variant="outline-light" className="motogo-btn-secondary">
                  TRABAJA CON NOSOTROS
                </Button>
              </div>
            </Col>

            <Col lg={5}>
              <div className="motogo-metrics-grid">
                <div className="motogo-metric-item">
                  <span className="metric-number">2.000+</span>
                  <span className="metric-label">PRODUCTOS</span>
                </div>
                <div className="motogo-metric-item">
                  <span className="metric-number">5.000+</span>
                  <span className="metric-label">CLIENTES</span>
                </div>
                <div className="motogo-metric-item">
                  <span className="metric-number">50+</span>
                  <span className="metric-label">TIENDAS</span>
                </div>
                <div className="motogo-metric-item">
                  <span className="metric-number">24/7</span>
                  <span className="metric-label">SOPORTE</span>
                </div>
              </div>
            </Col>
          </Row>
        </Container>

        <section className="motogo-trust-section py-5">
          <Container>
            <div className="text-center mb-5">
              <h2 className="motogo-section-title">LA PLATAFORMA MÁS CONFIABLE DE BOGOTÁ</h2>
              <p className="motogo-section-subtitle mt-2">
                Todo lo que necesitas para mantener tu moto andando sin frenos ni rodeos.
              </p>
            </div>

            <Row className="g-4">
              <Col md={6} lg={3}>
                <div className="motogo-trust-card">
                  <span className="trust-number">01</span>
                  <div className="trust-tag">EXPRESS</div>
                  <h3 className="trust-title">ENTREGA EXPRESS</h3>
                  <p className="trust-text">Mismo día en toda Bogotá. Sin excusas, sin demoras.</p>
                </div>
              </Col>

              <Col md={6} lg={3}>
                <div className="motogo-trust-card">
                  <span className="trust-number">02</span>
                  <div className="trust-tag">SEGURIDAD</div>
                  <h3 className="trust-title">COMPRA SEGURA</h3>
                  <p className="trust-text">Protección total al comprador. Garantía en cada pedido.</p>
                </div>
              </Col>

              <Col md={6} lg={3}>
                <div className="motogo-trust-card">
                  <span className="trust-number">03</span>
                  <div className="trust-tag">CALIDAD</div>
                  <h3 className="trust-title">CALIDAD GARANTIZADA</h3>
                  <p className="trust-text">Repuestos originales y genéricos certificados.</p>
                </div>
              </Col>

              <Col md={6} lg={3}>
                <div className="motogo-trust-card">
                  <span className="trust-number">04</span>
                  <div className="trust-tag">24/7</div>
                  <h3 className="trust-title">SOPORTE 24/7</h3>
                  <p className="trust-text">Atención al cliente disponible todos los días.</p>
                </div>
              </Col>
            </Row>
          </Container>
        </section>

        <section className="motogo-categories-section py-5">
          <Container>
            <div className="text-center mb-5">
              <h2 className="motogo-section-title">CATEGORÍAS PRINCIPALES</h2>
              <p className="motogo-section-subtitle mt-2">
                Encuentra rápido lo que buscas según el sistema o necesidad de tu moto.
              </p>
            </div>

            <Row className="g-4">
              <Col sm={6} lg={3}>
                <div className="motogo-category-card">
                  <div className="category-tag">TRANSMISIÓN</div>
                  <h3 className="category-title">MOTOR Y TRANSMISIÓN</h3>
                  <p className="category-text">Kits de arrastre, pistones, empaques, guayas y lubricantes.</p>
                </div>
              </Col>

              <Col sm={6} lg={3}>
                <div className="motogo-category-card">
                  <div className="category-tag">FRENOS</div>
                  <h3 className="category-title">FRENOS Y SUSPENSIÓN</h3>
                  <p className="category-text">Pastillas, discos, bandas, retenedores y amortiguación.</p>
                </div>
              </Col>

              <Col sm={6} lg={3}>
                <div className="motogo-category-card">
                  <div className="category-tag">ELÉCTRICO</div>
                  <h3 className="category-title">ELÉCTRICO E ILUMINACIÓN</h3>
                  <p className="category-text">Baterías, farolas, direccionales, reguladores y comandos.</p>
                </div>
              </Col>

              <Col sm={6} lg={3}>
                <div className="motogo-category-card">
                  <div className="category-tag">ACCESORIOS</div>
                  <h3 className="category-title">KITS Y ACCESORIOS</h3>
                  <p className="category-text">Kits de emergencia, espejos, defensas y protección diaria.</p>
                </div>
              </Col>
            </Row>
          </Container>
        </section>

        <section className="motogo-cta-section py-5">
          <Container>
            <div className="motogo-cta-box d-flex flex-column flex-lg-row align-items-lg-center justify-content-between gap-4">
              <div>
                <span className="motogo-badge">PEDIDOS RÁPIDOS EN BOGOTÁ</span>
                <h2 className="motogo-cta-title mt-2 mb-1">¿Listo para equipar tu moto hoy?</h2>
                <p className="motogo-section-subtitle mb-0">
                  Accede con tu cuenta o regístrate para explorar el catálogo y gestionar tus pedidos.
                </p>
              </div>
              <div className="d-flex flex-wrap gap-3">
                <Button as={Link as any} to="/login" className="motogo-btn-primary">
                  INICIAR SESIÓN
                </Button>
                <Button as={Link as any} to="/account/register" variant="outline-light" className="motogo-btn-secondary">
                  CREAR CUENTA
                </Button>
              </div>
            </div>
          </Container>
        </section>
      </div>
    );
  }

  /* 4. CATÁLOGO DE USUARIO / ADMINISTRADOR con imágenes user.png, user1.png, etc. */
  const repuestosFiltrados = repuestos.filter(item => {
    const coincideCategoria = categoriaFiltro === 'Todas' || item.categoria === categoriaFiltro;
    const texto = busquedaRepuesto.trim().toLowerCase();
    const coincideTexto =
      !texto ||
      item.nombre.toLowerCase().includes(texto) ||
      item.compatibilidad.toLowerCase().includes(texto);
    return coincideCategoria && coincideTexto;
  });

  return (
    <div className="motogo-home py-5">
      <Container>
        <div className="d-flex flex-wrap justify-content-between align-items-end gap-3 mb-4">
          <div>
            <span className="motogo-badge">
              {isAdmin ? 'CATÁLOGO ADMINISTRADOR · BOGOTÁ' : 'CATÁLOGO DE REPUESTOS · BOGOTÁ'}
            </span>
            <h1 className="motogo-role-title mt-2">TODOS LOS REPUESTOS</h1>
            <p className="motogo-section-subtitle mb-0">
              Sesión activa: <strong>{account.login}</strong> · Repuestos listos para envío en Bogotá.
            </p>
          </div>
        </div>

        <Row className="g-3 mb-4">
          <Col md={6}>
            <Form.Control
              type="text"
              placeholder="Buscar repuesto o moto (ej. DR 150, pastillas, kit arrastre)..."
              value={busquedaRepuesto}
              onChange={e => setBusquedaRepuesto(e.target.value)}
              className="motogo-input"
            />
          </Col>
          <Col md={6}>
            <Form.Select
              value={categoriaFiltro}
              onChange={e => setCategoriaFiltro(e.target.value)}
              className="motogo-input"
            >
              <option value="Todas">Todas las categorías</option>
              <option value="Motor y Transmisión">Motor y Transmisión</option>
              <option value="Frenos y Suspensión">Frenos y Suspensión</option>
              <option value="Eléctrico e Iluminación">Eléctrico e Iluminación</option>
              <option value="Kits y Accesorios">Kits y Accesorios</option>
            </Form.Select>
          </Col>
        </Row>

        <Row className="g-4">
          {repuestosFiltrados.map(repuesto => (
            <Col sm={6} lg={3} key={repuesto.id}>
              <div className="motogo-product-card d-flex flex-column justify-content-between">
                <div>
                  <div className="product-image-wrap mb-3">
                    <img
                      src={repuesto.imagen}
                      alt={repuesto.nombre}
                      className="product-image"
                      loading="lazy"
                    />
                  </div>
                  <span className="row-meta">{repuesto.categoria}</span>
                  <h2 className="category-title mt-1">{repuesto.nombre}</h2>
                  <p className="category-text">{repuesto.compatibilidad}</p>
                </div>

                <div className="mt-4 pt-3 border-top border-secondary border-opacity-25 d-flex justify-content-between align-items-center">
                  <span className="row-price">{formatCOP(repuesto.precioNumero)}</span>
                  <span className="row-meta">{repuesto.stock} disp.</span>
                </div>
              </div>
            </Col>
          ))}
        </Row>
      </Container>
    </div>
  );
};

export default Home;
