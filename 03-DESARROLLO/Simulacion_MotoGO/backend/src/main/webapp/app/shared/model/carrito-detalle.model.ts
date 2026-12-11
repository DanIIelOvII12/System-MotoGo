import dayjs from 'dayjs';

import { ICarrito } from 'app/shared/model/carrito.model';
import { ITiendaProducto } from 'app/shared/model/tienda-producto.model';

export interface ICarritoDetalle {
  id?: number;
  cantidad?: number;
  precioUnitario?: number;
  subtotal?: number;
  fechaAgregado?: dayjs.Dayjs | null;
  tiendaProducto?: ITiendaProducto;
  carrito?: ICarrito;
}

export const defaultValue: Readonly<ICarritoDetalle> = {};
