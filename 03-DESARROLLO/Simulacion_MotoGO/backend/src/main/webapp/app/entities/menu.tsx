import React from 'react';
import { Link } from 'react-router';

interface EntityCardItem {
  to: string;
  label: string;
  icon: React.ReactNode;
}

const svgBase = {
  width: 15,
  height: 15,
  viewBox: '0 0 24 24',
  fill: 'none',
  stroke: 'currentColor',
  strokeWidth: 2,
  strokeLinecap: 'round' as const,
  strokeLinejoin: 'round' as const,
};

const entityCards: EntityCardItem[] = [
  {
    to: '/tipo-documento',
    label: 'Tipo Documento',
    icon: (
      <svg {...svgBase}>
        <rect x="2" y="5" width="20" height="14" rx="2" />
        <line x1="6" y1="10" x2="11" y2="10" />
        <line x1="6" y1="14" x2="13" y2="14" />
        <circle cx="17" cy="11.5" r="1.5" />
      </svg>
    ),
  },
  {
    to: '/repartidor',
    label: 'Repartidor',
    icon: (
      <svg {...svgBase}>
        <path d="M5 14a7 7 0 0 1 14 0v3H5v-3z" />
        <path d="M9 14h6" />
        <path d="M3 17h18" />
      </svg>
    ),
  },
  {
    to: '/cliente',
    label: 'Cliente',
    icon: (
      <svg {...svgBase}>
        <path d="M20 21v-2a4 4 0 0 0-4-4H8a4 4 0 0 0-4 4v2" />
        <circle cx="12" cy="7" r="4" />
      </svg>
    ),
  },
  {
    to: '/direccion',
    label: 'Direccion',
    icon: (
      <svg {...svgBase}>
        <path d="M21 10c0 7-9 13-9 13s-9-6-9-13a9 9 0 0 1 18 0z" />
        <circle cx="12" cy="10" r="3" />
      </svg>
    ),
  },
  {
    to: '/tienda',
    label: 'Tienda',
    icon: (
      <svg {...svgBase}>
        <path d="M3 9l9-7 9 7v11a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2z" />
        <polyline points="9 22 9 12 15 12 15 22" />
      </svg>
    ),
  },
  {
    to: '/categoria-especifica',
    label: 'Categoria Especifica',
    icon: (
      <svg {...svgBase}>
        <path d="M20.59 13.41l-7.17 7.17a2 2 0 0 1-2.83 0L2 12V2h10l8.59 8.59a2 2 0 0 1 0 2.82z" />
        <line x1="7" y1="7" x2="7.01" y2="7" />
      </svg>
    ),
  },
  {
    to: '/tienda-producto',
    label: 'Tienda Producto',
    icon: (
      <svg {...svgBase}>
        <path d="M6 2 3 6v14a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2V6l-3-4z" />
        <line x1="3" y1="6" x2="21" y2="6" />
        <path d="M16 10a4 4 0 0 1-8 0" />
      </svg>
    ),
  },
  {
    to: '/producto',
    label: 'Producto',
    icon: (
      <svg {...svgBase}>
        <path d="M21 16V8a2 2 0 0 0-1-1.73l-7-4a2 2 0 0 0-2 0l-7 4A2 2 0 0 0 3 8v8a2 2 0 0 0 1 1.73l7 4a2 2 0 0 0 2 0l7-4A2 2 0 0 0 21 16z" />
        <polyline points="3.27 6.96 12 12.01 20.73 6.96" />
        <line x1="12" y1="22.08" x2="12" y2="12" />
      </svg>
    ),
  },
  {
    to: '/categoria-producto',
    label: 'Categoria Producto',
    icon: (
      <svg {...svgBase}>
        <rect x="3" y="3" width="7" height="7" />
        <rect x="14" y="3" width="7" height="7" />
        <rect x="14" y="14" width="7" height="7" />
        <rect x="3" y="14" width="7" height="7" />
      </svg>
    ),
  },
  {
    to: '/marca-moto',
    label: 'Marca Moto',
    icon: (
      <svg {...svgBase}>
        <path d="M12 2L2 7l10 5 10-5-10-5z" />
        <path d="M2 17l10 5 10-5" />
        <path d="M2 12l10 5 10-5" />
      </svg>
    ),
  },
  {
    to: '/modelo-moto',
    label: 'Modelo Moto',
    icon: (
      <svg {...svgBase}>
        <circle cx="5.5" cy="17.5" r="3.5" />
        <circle cx="18.5" cy="17.5" r="3.5" />
        <path d="M15 6h5l1 5" />
        <path d="M9 17.5h6l-3-6-3 6z" />
      </svg>
    ),
  },
  {
    to: '/compatibilidad-producto',
    label: 'Compatibilidad Producto',
    icon: (
      <svg {...svgBase}>
        <circle cx="12" cy="12" r="3" />
        <path d="M19.4 15a1.65 1.65 0 0 0 .33 1.82l.06.06a2 2 0 1 1-2.83 2.83l-.06-.06a1.65 1.65 0 0 0-1.82-.33 1.65 1.65 0 0 0-1 1.51V21a2 2 0 0 1-4 0v-.09A1.65 1.65 0 0 0 9 19.4a1.65 1.65 0 0 0-1.82.33l-.06.06a2 2 0 1 1-2.83-2.83l.06-.06a1.65 1.65 0 0 0 .33-1.82 1.65 1.65 0 0 0-1.51-1H3a2 2 0 0 1 0-4h.09A1.65 1.65 0 0 0 4.6 9a1.65 1.65 0 0 0-.33-1.82l-.06-.06a2 2 0 1 1 2.83-2.83l.06.06a1.65 1.65 0 0 0 1.82.33H9a1.65 1.65 0 0 0 1-1.51V3a2 2 0 0 1 4 0v.09a1.65 1.65 0 0 0 1 1.51 1.65 1.65 0 0 0 1.82-.33l.06-.06a2 2 0 1 1 2.83 2.83l-.06.06a1.65 1.65 0 0 0-.33 1.82V9a1.65 1.65 0 0 0 1.51 1H21a2 2 0 0 1 0 4h-.09a1.65 1.65 0 0 0-1.51 1z" />
      </svg>
    ),
  },
  {
    to: '/tienda-categoria',
    label: 'Tienda Categoria',
    icon: (
      <svg {...svgBase}>
        <path d="M4 19.5A2.5 2.5 0 0 1 6.5 17H20" />
        <path d="M6.5 2H20v20H6.5A2.5 2.5 0 0 1 4 19.5v-15A2.5 2.5 0 0 1 6.5 2z" />
      </svg>
    ),
  },
  {
    to: '/pedido',
    label: 'Pedido',
    icon: (
      <svg {...svgBase}>
        <path d="M14 2H6a2 2 0 0 0-2 2v16a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2V8z" />
        <polyline points="14 2 14 8 20 8" />
        <line x1="16" y1="13" x2="8" y2="13" />
        <line x1="16" y1="17" x2="8" y2="17" />
      </svg>
    ),
  },
  {
    to: '/factura',
    label: 'Factura',
    icon: (
      <svg {...svgBase}>
        <path d="M4 2v20l2-1 2 1 2-1 2 1 2-1 2 1 2-1 2 1V2l-2 1-2-1-2 1-2-1-2 1-2-1-2 1-2-1z" />
        <line x1="8" y1="9" x2="16" y2="9" />
        <line x1="8" y1="13" x2="16" y2="13" />
      </svg>
    ),
  },
  {
    to: '/metodo-pago',
    label: 'Metodo Pago',
    icon: (
      <svg {...svgBase}>
        <rect x="1" y="4" width="22" height="16" rx="2" ry="2" />
        <line x1="1" y1="10" x2="23" y2="10" />
      </svg>
    ),
  },
  {
    to: '/pago',
    label: 'Pago',
    icon: (
      <svg {...svgBase}>
        <line x1="12" y1="1" x2="12" y2="23" />
        <path d="M17 5H9.5a3.5 3.5 0 0 0 0 7h5a3.5 3.5 0 0 1 0 7H6" />
      </svg>
    ),
  },
  {
    to: '/vehiculo',
    label: 'Vehiculo',
    icon: (
      <svg {...svgBase}>
        <circle cx="5.5" cy="17.5" r="3.5" />
        <circle cx="18.5" cy="17.5" r="3.5" />
        <path d="M15 6h5l1 5" />
        <path d="M9 17.5h6l-3-6-3 6z" />
      </svg>
    ),
  },
  {
    to: '/tipo-vehiculo',
    label: 'Tipo Vehiculo',
    icon: (
      <svg {...svgBase}>
        <polygon points="13 2 3 14 12 14 11 22 21 10 12 10 13 2" />
      </svg>
    ),
  },
  {
    to: '/carrito',
    label: 'Carrito',
    icon: (
      <svg {...svgBase}>
        <circle cx="9" cy="21" r="1" />
        <circle cx="20" cy="21" r="1" />
        <path d="M1 1h4l2.68 13.39a2 2 0 0 0 2 1.61h9.72a2 2 0 0 0 2-1.61L23 6H6" />
      </svg>
    ),
  },
  {
    to: '/carrito-detalle',
    label: 'Carrito Detalle',
    icon: (
      <svg {...svgBase}>
        <line x1="8" y1="6" x2="21" y2="6" />
        <line x1="8" y1="12" x2="21" y2="12" />
        <line x1="8" y1="18" x2="21" y2="18" />
        <line x1="3" y1="6" x2="3.01" y2="6" />
        <line x1="3" y1="12" x2="3.01" y2="12" />
        <line x1="3" y1="18" x2="3.01" y2="18" />
      </svg>
    ),
  },
  {
    to: '/ciudad',
    label: 'Ciudad',
    icon: (
      <svg {...svgBase}>
        <rect x="4" y="2" width="16" height="20" rx="2" ry="2" />
        <line x1="9" y1="6" x2="9" y2="6.01" />
        <line x1="15" y1="6" x2="15" y2="6.01" />
        <line x1="9" y1="10" x2="9" y2="10.01" />
        <line x1="15" y1="10" x2="15" y2="10.01" />
        <line x1="9" y1="14" x2="9" y2="14.01" />
        <line x1="15" y1="14" x2="15" y2="14.01" />
      </svg>
    ),
  },
  {
    to: '/departamento',
    label: 'Departamento',
    icon: (
      <svg {...svgBase}>
        <polygon points="1 6 1 22 8 18 16 22 23 18 23 2 16 6 8 2 1 6" />
        <line x1="8" y1="2" x2="8" y2="18" />
        <line x1="16" y1="6" x2="16" y2="22" />
      </svg>
    ),
  },
];

const EntitiesMenu = () => {
  return (
    <div
      style={{
        display: 'flex',
        flexDirection: 'column',
        gap: '0.35rem',
        padding: '0.35rem',
        minWidth: '240px',
      }}
    >
      {entityCards.map(item => (
        <Link
          key={item.to}
          to={item.to}
          style={{
            display: 'flex',
            alignItems: 'center',
            gap: '0.65rem',
            padding: '0.52rem 0.72rem',
            borderRadius: '9px',
            backgroundColor: '#232327',
            border: '1px solid rgba(255, 255, 255, 0.08)',
            color: '#f4f4f5',
            fontSize: '0.88rem',
            fontWeight: 500,
            textDecoration: 'none',
            transition: 'all 0.15s ease',
          }}
          onMouseEnter={e => {
            e.currentTarget.style.backgroundColor = 'rgba(213, 0, 0, 0.16)';
            e.currentTarget.style.borderColor = 'rgba(213, 0, 0, 0.65)';
            e.currentTarget.style.color = '#ffffff';
          }}
          onMouseLeave={e => {
            e.currentTarget.style.backgroundColor = '#232327';
            e.currentTarget.style.borderColor = 'rgba(255, 255, 255, 0.08)';
            e.currentTarget.style.color = '#f4f4f5';
          }}
        >
          <span
            style={{
              display: 'inline-flex',
              alignItems: 'center',
              justifyContent: 'center',
              width: '26px',
              height: '26px',
              borderRadius: '7px',
              backgroundColor: 'rgba(213, 0, 0, 0.15)',
              color: '#ff3b3b',
              flexShrink: 0,
            }}
          >
            {item.icon}
          </span>
          <span>{item.label}</span>
        </Link>
      ))}
      {/* jhipster-needle-add-entity-to-menu - JHipster will add entities to the menu here */}
    </div>
  );
};

export default EntitiesMenu;
