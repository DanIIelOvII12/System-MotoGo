import { IDepartamento } from 'app/shared/model/departamento.model';

export interface ICiudad {
  id?: number;
  nombreCiudad?: string;
  departamento?: IDepartamento;
}

export const defaultValue: Readonly<ICiudad> = {};
