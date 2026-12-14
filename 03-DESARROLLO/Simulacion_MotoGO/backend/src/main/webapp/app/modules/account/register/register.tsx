import React, { useEffect, useState } from 'react';
import { ValidatedField, ValidatedForm, isEmail } from 'react-jhipster';
import { Link } from 'react-router';

import { toast } from 'react-toastify';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import PasswordStrengthBar from 'app/shared/layout/password/password-strength-bar';

import { handleRegister, reset } from './register.reducer';

import './register.scss';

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

  const handleValidSubmit = (values: Record<string, any>) => {
    const domUsername = (document.querySelector('#register-form input[name="username"]') as HTMLInputElement | null)?.value;
    const domEmail = (document.querySelector('#register-form input[name="email"]') as HTMLInputElement | null)?.value;
    const domPassword = (document.querySelector('#register-form input[name="firstPassword"]') as HTMLInputElement | null)?.value;

    const rawUsername = values?.username ?? domUsername ?? '';
    const rawEmail = values?.email ?? domEmail ?? '';
    const rawPassword = values?.firstPassword ?? domPassword ?? password;

    const cleanUsername = rawUsername.toString().trim().toLowerCase().replace(/\s+/g, '');
    const cleanEmail = rawEmail.toString().trim();

    if (!cleanUsername) {
      toast.error('Ingresa un nombre de usuario.');
      return;
    }

    dispatch(
      handleRegister({
        login: cleanUsername,
        email: cleanEmail,
        password: rawPassword,
        langKey: 'es',
      }),
    );
  };

  const updatePassword = event => setPassword(event?.target?.value ?? '');

  const successMessage = useAppSelector(state => state.register.successMessage);
  const errorMessage = useAppSelector(state => state.register.errorMessage);

  useEffect(() => {
    if (successMessage) {
      toast.success(successMessage);
    }
  }, [successMessage]);

  useEffect(() => {
    if (errorMessage) {
      toast.error(errorMessage);
    }
  }, [errorMessage]);

  return (
    <div className="motogo-register-wrapper" data-cy="registerTitle">
      <div className="motogo-register-card" id="register-title">
        <div className="motogo-register-header">
          <img src="content/images/motogo.png" alt="MOTOGO" className="motogo-register-logo" />
          <h4 className="motogo-register-title">CREAR CUENTA</h4>
          <p className="motogo-register-subtitle">Únete a la comunidad de motociclistas</p>
        </div>

        <ValidatedForm mode="onSubmit" id="register-form" onSubmit={handleValidSubmit}>
          <div className="motogo-reg-field">
            <ValidatedField
              name="username"
              label="Usuario"
              placeholder="Nombre de usuario"
              validate={{
                required: { value: true, message: 'Su nombre de usuario es obligatorio.' },
                minLength: { value: 1, message: 'Su nombre de usuario debe tener al menos 1 caracter.' },
                maxLength: { value: 50, message: 'Su nombre de usuario no puede tener más de 50 caracteres.' },
              }}
              data-cy="username"
            />
          </div>

          <div className="motogo-reg-field">
            <ValidatedField
              name="email"
              label="Correo electrónico"
              placeholder="Su correo electrónico"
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

          <div className="motogo-reg-field">
            <ValidatedField
              name="firstPassword"
              label="Contraseña"
              placeholder="Contraseña"
              type="password"
              onChange={updatePassword}
              validate={{
                required: { value: true, message: 'Se requiere que ingrese una contraseña.' },
                minLength: { value: 4, message: 'Se requiere que su contraseña tenga por lo menos 4 caracteres.' },
                maxLength: { value: 50, message: 'Su contraseña no puede tener más de 50 caracteres.' },
              }}
              data-cy="firstPassword"
            />
          </div>

          <div className="motogo-password-strength">
            <PasswordStrengthBar password={password} />
          </div>

          <div className="motogo-reg-field">
            <ValidatedField
              name="secondPassword"
              label="Confirmación de la contraseña"
              placeholder="Confirmación de la contraseña"
              type="password"
              validate={{
                required: { value: true, message: 'Se requiere que confirme la contraseña.' },
                minLength: {
                  value: 4,
                  message: 'Se requiere que su contraseña de confirmación tenga por lo menos 4 caracteres.',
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

          <div className="motogo-terms-row">
            <input
              id="motogo-accept-terms"
              type="checkbox"
              checked={acceptedTerms}
              onChange={e => setAcceptedTerms(e.target.checked)}
              required
            />
            <label htmlFor="motogo-accept-terms">
              Acepto los <Link to="/terms">términos y condiciones</Link> y la{' '}
              <Link to="/privacy">política de privacidad</Link>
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
