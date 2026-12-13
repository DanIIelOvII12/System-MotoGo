import React from 'react';
import { NavItem, NavLink, NavbarBrand } from 'react-bootstrap';
import { NavLink as Link } from 'react-router';

import { faHome } from '@fortawesome/free-solid-svg-icons';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import logo from '/content/images/motogo.png';

export const BrandIcon = props => (
  <div {...props} className="brand-icon">
    <img src={logo} alt="MotoGO" />
  </div>
);

export const Brand = () => (
  <NavbarBrand as={Link} to="/" className="brand-logo d-flex align-items-center">
    <BrandIcon />
    <span className="brand-title">
      MOTO<span className="brand-title-accent">GO</span>
    </span>
  </NavbarBrand>
);

export const Home = () => (
  <NavItem>
    <NavLink as={Link} to="/" className="d-flex align-items-center motogo-nav-link">
      <FontAwesomeIcon icon={faHome} className="me-1" />
      <span>Inicio</span>
    </NavLink>
  </NavItem>
);
