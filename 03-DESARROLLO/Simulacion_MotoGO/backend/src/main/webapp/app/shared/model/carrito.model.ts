import dayjs from 'dayjs';

import { ICliente } from 'app/shared/model/cliente.model';

export interface ICarrito {
  id?: number;
  fechaActualizacion?: dayjs.Dayjs | null;
  cliente?: ICliente;
}

export const defaultValue: Readonly<ICarrito> = {};
