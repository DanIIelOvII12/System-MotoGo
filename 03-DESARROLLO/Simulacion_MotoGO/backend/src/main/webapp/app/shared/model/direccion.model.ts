import dayjs from 'dayjs';

import { ICiudad } from 'app/shared/model/ciudad.model';
import { ICliente } from 'app/shared/model/cliente.model';

export interface IDireccion {
  id?: number;
  tipoLugar?: string;
  direccion?: string;
  barrio?: string;
  codigoPostal?: string | null;
  info?: string | null;
  fechaRegistro?: dayjs.Dayjs | null;
  cliente?: ICliente;
  ciudad?: ICiudad;
}

export const defaultValue: Readonly<IDireccion> = {};
