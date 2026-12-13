import './footer.scss';

import React from 'react';
import { Col, Container, Row } from 'react-bootstrap';
import { Link } from 'react-router';

import logo from '/content/images/motogo.png';

const Footer = () => {
  return (
    <footer className="motogo-footer">
      <Container className="py-5">
        <Row className="gy-4">
          {/* Columna de marca, descripción y redes */}
          <Col lg={4} md={6}>
            <Link to="/" className="footer-brand-link d-inline-flex align-items-center gap-2">
              <img src={logo} alt="MotoGO" className="footer-logo" />
              <span className="footer-brand">
                MOTO<span className="footer-brand-accent">GO</span>
              </span>
            </Link>
            <p className="footer-description mt-3">
              Tu marketplace de confianza para repuestos de motos en Bogotá.
            </p>
            <div className="footer-socials d-flex gap-2 mt-4">
              <a href="#facebook" className="footer-social-btn" aria-label="Facebook">
                f
              </a>
              <a href="#instagram" className="footer-social-btn" aria-label="Instagram">
                ◎
              </a>
              <a href="#twitter" className="footer-social-btn" aria-label="Twitter">
                𝕏
              </a>
            </div>
          </Col>

          {/* Columna Empresa */}
          <Col lg={2} md={6} sm={6}>
            <h3 className="footer-heading">EMPRESA</h3>
            <ul className="footer-links list-unstyled mt-3">
              <li>
                <Link to="/">Sobre nosotros</Link>
              </li>
              <li>
                <Link to="/account/register">Trabaja con nosotros</Link>
              </li>
              <li>
                <Link to="/">Blog</Link>
              </li>
              <li>
                <Link to="/">Prensa</Link>
              </li>
            </ul>
          </Col>

          {/* Columna Ayuda */}
          <Col lg={3} md={6} sm={6}>
            <h3 className="footer-heading">AYUDA</h3>
            <ul className="footer-links list-unstyled mt-3">
              <li>
                <Link to="/">Preguntas frecuentes</Link>
              </li>
              <li>
                <Link to="/">Envíos y devoluciones</Link>
              </li>
              <li>
                <Link to="/">Garantías</Link>
              </li>
              <li>
                <Link to="/">Términos y condiciones</Link>
              </li>
            </ul>
          </Col>

          {/* Columna Contacto */}
          <Col lg={3} md={6} sm={6}>
            <h3 className="footer-heading">CONTACTO</h3>
            <ul className="footer-contact list-unstyled mt-3">
              <li>
                <span className="contact-icon" aria-hidden="true">
                  ⌖
                </span>
                <span>Bogotá, Colombia</span>
              </li>
              <li>
                <span className="contact-icon" aria-hidden="true">
                  ☎
                </span>
                <span>+57 601 123 4567</span>
              </li>
              <li>
                <span className="contact-icon" aria-hidden="true">
                  ✉
                </span>
                <span>soporte@motogo.com</span>
              </li>
            </ul>
          </Col>
        </Row>

        {/* Barra inferior legal */}
        <div className="footer-bottom mt-5 pt-4 d-flex flex-column flex-md-row justify-content-between align-items-center gap-3">
          <p className="mb-0">© 2026 MOTOGO. Todos los derechos reservados.</p>
          <div className="footer-legal-links d-flex flex-wrap gap-4">
            <Link to="/">PRIVACIDAD</Link>
            <Link to="/">TÉRMINOS</Link>
            <Link to="/">COOKIES</Link>
          </div>
        </div>
      </Container>
    </footer>
  );
};

export default Footer;
