import React, { useEffect, useState } from 'react';
import { ValidatedField, ValidatedForm, isEmail } from 'react-jhipster';
import { Link } from 'react-router';

import { toast } from 'react-toastify';

import { useAppDispatch, useAppSelector } from 'app/config/store';

import { handleRegister, reset } from './register.reducer';

import './register.scss';

const buildLoginFromFullName = (fullName: string, email: string): string => {
  const normalized = (fullName || '')
    .normalize('NFD')
    .replace(/[\u0300-\u036f]/g, '')
    .toLowerCase()
    .replace(/[^a-z0-9._-]/g, '');

  if (normalized.length >= 1) {
    return normalized.slice(0, 50);
  }
  const emailPrefix = (email || '').split('@')[0].replace(/[^a-z0-9._-]/g, '');
  return (emailPrefix || 'usuario').slice(0, 50);
};

export const RegisterPage = () => {
  const [password, setPassword] = useState('');
  const [acceptedTerms, setAcceptedTerms] = useState(false);
  const dispatch = useAppDispatch();

  useEffect(
    () => () => {
      dispatch(reset());
    },
    [],
  );

  const handleValidSubmit = ({ fullName, email, firstPassword }: Record<string, any>) => {
    const login = buildLoginFromFullName(fullName, email);
    dispatch(handleRegister({ login, email, password: firstPassword, langKey: 'es' }));
  };

  const updatePassword = event => setPassword(event.target.value);

  const successMessage = useAppSelector(state => state.register.successMessage);

  useEffect(() => {
    if (successMessage) {
      toast.success(successMessage);
    }
  }, [successMessage]);

  return (
    <div className="motogo-register-wrapper" data-cy="registerTitle">
      <div className="motogo-register-card" id="register-title">
        <div className="motogo-register-header">
          <img src="content/images/motogo.png" alt="MOTOGO" className="motogo-register-logo" />
          <h1 className="motogo-register-title">CREAR CUENTA</h1>
          <p className="motogo-register-subtitle">Únete a la comunidad de motociclistas</p>
        </div>

        <ValidatedForm mode="all" id="register-form" onSubmit={handleValidSubmit}>
          <div className="motogo-reg-field">
            <div className="motogo-input-wrap">
              <span className="motogo-input-icon" aria-hidden="true">
                <svg width="17" height="17" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2">
                  <path d="M20 21v-2a4 4 0 0 0-4-4H8a4 4 0 0 0-4 4v2" />
                  <circle cx="12" cy="7" r="4" />
                </svg>
              </span>
              <ValidatedField
                name="fullName"
                label="Nombre completo"
                placeholder="Juan Pérez"
                validate={{
                  required: { value: true, message: 'Su nombre completo es obligatorio.' },
                  minLength: { value: 2, message: 'Su nombre completo debe tener al menos 2 caracteres.' },
                  maxLength: { value: 100, message: 'Su nombre completo no puede tener más de 100 caracteres.' },
                }}
                data-cy="fullName"
              />
            </div>
          </div>

          <div className="motogo-reg-field">
            <div className="motogo-input-wrap">
              <span className="motogo-input-icon" aria-hidden="true">
                <svg width="17" height="17" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2">
                  <rect width="20" height="16" x="2" y="4" rx="2" />
                  <path d="m22 7-8.97 5.7a1.94 1.94 0 0 1-2.06 0L2 7" />
                </svg>
              </span>
              <ValidatedField
                name="email"
                label="Correo electrónico"
                placeholder="juan@email.com"
                type="email"
                validate={{
                  required: { value: true, message: 'Se requiere un correo electrónico.' },
                  minLength: { value: 5, message: 'Se requiere que su correo electrónico tenga por lo menos 5 caracteres.' },
                  maxLength: { value: 254, message: 'Su correo electrónico no puede tener más de 254 caracteres.' },
                  validate: v => isEmail(v) || 'Su correo electrónico no es válido.',
                }}
                data-cy="email"
              />
            </div>
          </div>

          <div className="motogo-reg-field">
            <div className="motogo-input-wrap">
              <span className="motogo-input-icon" aria-hidden="true">
                <svg width="17" height="17" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2">
                  <path d="M22 16.92v3a2 2 0 0 1-2.18 2 19.79 19.79 0 0 1-8.63-3.07 19.5 19.5 0 0 1-6-6 19.79 19.79 0 0 1-3.07-8.67A2 2 0 0 1 4.11 2h3a2 2 0 0 1 2 1.72 12.84 12.84 0 0 0 .7 2.81 2 2 0 0 1-.45 2.11L8.09 9.91a16 16 0 0 0 6 6l1.27-1.27a2 2 0 0 1 2.11-.45 12.84 12.84 0 0 0 2.81.7A2 2 0 0 1 22 16.92z" />
                </svg>
              </span>
              <ValidatedField
                name="phone"
                label="Teléfono"
                placeholder="+57 300 123 4567"
                type="text"
                validate={{
                  required: { value: true, message: 'El teléfono es obligatorio.' },
                  minLength: { value: 7, message: 'Ingrese un número de teléfono válido.' },
                  maxLength: { value: 25, message: 'El teléfono no puede superar 25 caracteres.' },
                }}
                data-cy="phone"
              />
            </div>
          </div>

          <div className="motogo-reg-field">
            <div className="motogo-input-wrap">
              <span className="motogo-input-icon" aria-hidden="true">
                <svg width="17" height="17" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2">
                  <path d="M20 10c0 6-8 12-8 12s-8-6-8-12a8 8 0 0 1 16 0Z" />
                  <circle cx="12" cy="10" r="3" />
                </svg>
              </span>
              <ValidatedField
                name="address"
                label="Dirección en Bogotá"
                placeholder="Calle 72 #10-50"
                type="text"
                validate={{
                  required: { value: true, message: 'La dirección en Bogotá es obligatoria.' },
                  minLength: { value: 5, message: 'Ingrese una dirección válida.' },
                  maxLength: { value: 150, message: 'La dirección no puede superar 150 caracteres.' },
                }}
                data-cy="address"
              />
            </div>
          </div>

          <div className="motogo-reg-field">
            <div className="motogo-input-wrap">
              <span className="motogo-input-icon" aria-hidden="true">
                <svg width="17" height="17" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2">
                  <rect width="18" height="11" x="3" y="11" rx="2" ry="2" />
                  <path d="M7 11V7a5 5 0 0 1 10 0v4" />
                </svg>
              </span>
              <ValidatedField
                name="firstPassword"
                label="Contraseña"
                placeholder="Mínimo 6 caracteres"
                type="password"
                onChange={updatePassword}
                validate={{
                  required: { value: true, message: 'Se requiere que ingrese una contraseña.' },
                  minLength: { value: 6, message: 'Se requiere que su contraseña tenga por lo menos 6 caracteres.' },
                  maxLength: { value: 50, message: 'Su contraseña no puede tener más de 50 caracteres.' },
                }}
                data-cy="firstPassword"
              />
            </div>
          </div>

          <div className="motogo-reg-field">
            <div className="motogo-input-wrap">
              <span className="motogo-input-icon" aria-hidden="true">
                <svg width="17" height="17" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2">
                  <rect width="18" height="11" x="3" y="11" rx="2" ry="2" />
                  <path d="M7 11V7a5 5 0 0 1 10 0v4" />
                </svg>
              </span>
              <ValidatedField
                name="secondPassword"
                label="Confirmar contraseña"
                placeholder="Confirma tu contraseña"
                type="password"
                validate={{
                  required: { value: true, message: 'Se requiere que confirme la contraseña.' },
                  minLength: {
                    value: 6,
                    message: 'Se requiere que su contraseña de confirmación tenga por lo menos 6 caracteres.',
                  },
                  maxLength: {
                    value: 50,
                    message: 'Su contraseña de confirmación no puede tener más de 50 caracteres.',
                  },
                  validate: v => v === password || '¡La contraseña y la confirmación de contraseña no coinciden!',
                }}
                data-cy="secondPassword"
              />
            </div>
          </div>

          <div className="motogo-terms-row">
            <input
              id="motogo-accept-terms"
              type="checkbox"
              checked={acceptedTerms}
              onChange={e => setAcceptedTerms(e.target.checked)}
              required
            />
            <label htmlFor="motogo-accept-terms">
              Acepto los{' '}
              <Link to="/terms" className="motogo-terms-link">
                términos y condiciones
              </Link>{' '}
              y la{' '}
              <Link to="/privacy" className="motogo-terms-link">
                política de privacidad
              </Link>
            </label>
          </div>

          <button id="register-submit" type="submit" data-cy="submit" className="motogo-reg-btn-submit">
            Crear Cuenta
          </button>
        </ValidatedForm>

        <div className="motogo-reg-footer">
          <span>¿Ya tienes cuenta?</span>
          <Link to="/login">Inicia sesión</Link>
        </div>
      </div>
    </div>
  );
};

export default RegisterPage;
