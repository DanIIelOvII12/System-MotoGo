import dayjs from 'dayjs';

import { EstadoPAGO } from 'app/shared/model/enumerations/estado-pago.model';
import { IMetodoPago } from 'app/shared/model/metodo-pago.model';
import { IPedido } from 'app/shared/model/pedido.model';

export interface IPago {
  id?: number;
  referenciaPago?: string;
  valorPagado?: number;
  fechaPago?: dayjs.Dayjs;
  estadoPago?: keyof typeof EstadoPAGO;
  observaciones?: string | null;
  pedido?: IPedido;
  metodoPago?: IMetodoPago;
}

export const defaultValue: Readonly<IPago> = {};
