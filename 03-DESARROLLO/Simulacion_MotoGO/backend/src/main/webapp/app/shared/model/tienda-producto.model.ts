import dayjs from 'dayjs';

import { Estado } from 'app/shared/model/enumerations/estado.model';
import { IProducto } from 'app/shared/model/producto.model';
import { ITienda } from 'app/shared/model/tienda.model';

export interface ITiendaProducto {
  id?: number;
  precio?: number;
  stock?: number;
  garantiaDias?: number | null;
  estado?: keyof typeof Estado;
  fechaPublicacion?: dayjs.Dayjs | null;
  fechaActualizacion?: dayjs.Dayjs | null;
  tienda?: ITienda;
  producto?: IProducto;
}

export const defaultValue: Readonly<ITiendaProducto> = {};
