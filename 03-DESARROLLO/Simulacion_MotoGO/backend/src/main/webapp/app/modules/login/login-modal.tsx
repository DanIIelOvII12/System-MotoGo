import React from 'react';
import { Alert, Form, Modal, ModalBody, ModalFooter, ModalHeader } from 'react-bootstrap';
import { ValidatedField } from 'react-jhipster';
import { Link } from 'react-router';

import { type FieldError, type FieldValues, useForm } from 'react-hook-form';

import './login.scss';

export interface ILoginModalProps {
  showModal: boolean;
  loginError: boolean;
  handleLogin: (username: string, password: string, rememberMe: boolean) => void;
  handleClose: () => void;
}

const LoginModal = (props: ILoginModalProps) => {
  const login = ({ username, password, rememberMe }: FieldValues) => {
    props.handleLogin(username, password, rememberMe);
  };

  const {
    handleSubmit,
    register,
    formState: { errors, touchedFields },
  } = useForm({ mode: 'onTouched' });

  const { loginError, handleClose } = props;

  const handleLoginSubmit = e => {
    handleSubmit(login)(e);
  };

  return (
    <Modal
      show={props.showModal}
      onHide={handleClose}
      backdrop="static"
      centered
      id="login-page"
      className="motogo-login-modal"
      autoFocus={false}
    >
      <Form onSubmit={handleLoginSubmit}>
        <ModalHeader closeButton>
          <div className="motogo-login-header w-100">
            <img src="content/images/motogo.png" alt="MOTOGO" className="motogo-login-logo" />
            <h4 id="login-title" data-cy="loginTitle" className="motogo-login-title">
              INICIAR SESIÓN
            </h4>
            <p className="motogo-login-subtitle">Ingresa a tu cuenta para continuar</p>
          </div>
        </ModalHeader>

        <ModalBody>
          {loginError && (
            <Alert variant="danger" data-cy="loginError" className="motogo-alert-danger">
              <strong>¡El inicio de sesión ha fallado!</strong> Por favor, revise las credenciales e intente de nuevo.
            </Alert>
          )}

          <div className="motogo-field">
            <ValidatedField
              name="username"
              label="Correo electrónico"
              placeholder="tu@email.com"
              required
              autoFocus
              data-cy="username"
              validate={{ required: 'Username cannot be empty!' }}
              register={register}
              error={errors.username as FieldError}
              isTouched={touchedFields.username}
            />
          </div>

          <div className="motogo-field">
            <ValidatedField
              name="password"
              type="password"
              label="Contraseña"
              placeholder="••••••••"
              required
              data-cy="password"
              validate={{ required: 'Password cannot be empty!' }}
              register={register}
              error={errors.password as FieldError}
              isTouched={touchedFields.password}
            />
          </div>

          <div className="motogo-options-row">
            <ValidatedField
              name="rememberMe"
              type="checkbox"
              check
              label="Recordarme"
              value={true}
              register={register}
            />
            <Link to="/account/reset/request" data-cy="forgetYourPasswordSelector" className="motogo-link-red">
              ¿Olvidaste tu contraseña?
            </Link>
          </div>

          <button type="submit" data-cy="submit" className="motogo-btn-submit">
            Iniciar Sesión
          </button>
        </ModalBody>

        <ModalFooter>
          <div className="motogo-footer-links">
            <span>¿No tienes cuenta?</span>
            <Link to="/account/register">Regístrate gratis</Link>
          </div>
          <button type="button" onClick={handleClose} tabIndex={1} className="motogo-btn-cancel">
            Cancelar
          </button>
        </ModalFooter>
      </Form>
    </Modal>
  );
};

export default LoginModal;
