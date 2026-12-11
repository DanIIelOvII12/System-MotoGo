import dayjs from 'dayjs';

import { IPedido } from 'app/shared/model/pedido.model';

export interface IFactura {
  id?: number;
  numFactura?: string;
  fechaEmision?: dayjs.Dayjs;
  subtotal?: number;
  impuestos?: number | null;
  costoEnvio?: number | null;
  total?: number;
  urlPdfContentType?: string | null;
  urlPdf?: string | null;
  pedido?: IPedido;
}

export const defaultValue: Readonly<IFactura> = {};
