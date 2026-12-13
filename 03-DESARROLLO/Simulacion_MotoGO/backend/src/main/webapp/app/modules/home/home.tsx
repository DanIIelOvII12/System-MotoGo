import './home.scss';

import React from 'react';
import { Alert, Button, Col, Container, Row } from 'react-bootstrap';
import { Link } from 'react-router';

import { useAppSelector } from 'app/config/store';

export const Home = () => {
  const account = useAppSelector(state => state.authentication.account);

  return (
    <div className="motogo-home">
      {/* Hero principal */}
      <Container className="py-5">
        <Row className="align-items-center g-5">
          <Col lg={7}>
            <span className="motogo-badge">MARKETPLACE DE MOTOS · BOGOTÁ, COLOMBIA</span>
            <h1 className="motogo-hero-title mt-3">
              REPUESTOS <span>DE MOTOS</span>
            </h1>
            <p className="motogo-hero-subtitle mt-3">
              Originales &amp; Genéricos con <strong>⚡ ENTREGA RÁPIDA</strong>
            </p>

            {account?.login ? (
              <div className="mt-4">
                <Alert variant="success" className="motogo-alert-success mb-0 d-inline-block">
                  Estás conectado como <strong>&quot;{account.login}&quot;</strong>.
                </Alert>
              </div>
            ) : (
              <div className="mt-4 d-flex flex-wrap gap-3 align-items-center">
                <Button as={Link as any} to="/login" className="motogo-btn-primary">
                  VER CATÁLOGO →
                </Button>
                <Button as={Link as any} to="/account/register" variant="outline-light" className="motogo-btn-secondary">
                  ▷ TRABAJA CON NOSOTROS
                </Button>
              </div>
            )}
          </Col>

          {/* Métricas rápidas */}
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

      {/* Sección de confianza */}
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
                <div className="trust-icon-box">⚡</div>
                <h3 className="trust-title">ENTREGA EXPRESS</h3>
                <p className="trust-text">Mismo día en toda Bogotá. Sin excusas, sin demoras.</p>
              </div>
            </Col>

            <Col md={6} lg={3}>
              <div className="motogo-trust-card">
                <span className="trust-number">02</span>
                <div className="trust-icon-box">🛡️</div>
                <h3 className="trust-title">COMPRA SEGURA</h3>
                <p className="trust-text">Protección total al comprador. Garantía en cada pedido.</p>
              </div>
            </Col>

            <Col md={6} lg={3}>
              <div className="motogo-trust-card">
                <span className="trust-number">03</span>
                <div className="trust-icon-box">📦</div>
                <h3 className="trust-title">CALIDAD GARANTIZADA</h3>
                <p className="trust-text">Repuestos originales y genéricos certificados.</p>
              </div>
            </Col>

            <Col md={6} lg={3}>
              <div className="motogo-trust-card">
                <span className="trust-number">04</span>
                <div className="trust-icon-box">🕒</div>
                <h3 className="trust-title">SOPORTE 24/7</h3>
                <p className="trust-text">Atención al cliente disponible todos los días.</p>
              </div>
            </Col>
          </Row>
        </Container>
      </section>

      {/* Categorías destacadas */}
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
                <div className="category-icon">⚙️</div>
                <h3 className="category-title">MOTOR Y TRANSMISIÓN</h3>
                <p className="category-text">Kits de arrastre, pistones, empaques, guayas y lubricantes.</p>
              </div>
            </Col>

            <Col sm={6} lg={3}>
              <div className="motogo-category-card">
                <div className="category-icon">🛑</div>
                <h3 className="category-title">FRENOS Y SUSPENSIÓN</h3>
                <p className="category-text">Pastillas, discos, bandas, retenedores y amortiguación.</p>
              </div>
            </Col>

            <Col sm={6} lg={3}>
              <div className="motogo-category-card">
                <div className="category-icon">💡</div>
                <h3 className="category-title">ELÉCTRICO E ILUMINACIÓN</h3>
                <p className="category-text">Baterías, farolas, direccionales, reguladores y comandos.</p>
              </div>
            </Col>

            <Col sm={6} lg={3}>
              <div className="motogo-category-card">
                <div className="category-icon">🧰</div>
                <h3 className="category-title">KITS Y ACCESORIOS</h3>
                <p className="category-text">Kits de emergencia, espejos, defensas y protección diaria.</p>
              </div>
            </Col>
          </Row>
        </Container>
      </section>

      {/* Bloque de llamado a la acción */}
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
};

export default Home;
