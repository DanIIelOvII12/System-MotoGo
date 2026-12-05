import dayjs from 'dayjs';

import { ICarritoDetalle } from 'app/shared/model/carrito-detalle.model';
import { ICliente } from 'app/shared/model/cliente.model';
import { IDireccion } from 'app/shared/model/direccion.model';
import { Estado } from 'app/shared/model/enumerations/estado.model';

export interface IPedido {
  id?: number;
  fechaRegistro?: dayjs.Dayjs;
  estado?: keyof typeof Estado;
  cliente?: ICliente;
  direccion?: IDireccion;
  carritoDetalle?: ICarritoDetalle;
}

export const defaultValue: Readonly<IPedido> = {};
