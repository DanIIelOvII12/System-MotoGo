import dayjs from 'dayjs';

import { ICliente } from 'app/shared/model/cliente.model';
import { Estado } from 'app/shared/model/enumerations/estado.model';

export interface ITienda {
  id?: number;
  nomTienda?: string;
  nit?: string;
  descripcion?: string | null;
  logoUrlContentType?: string | null;
  logoUrl?: string | null;
  telTienda?: string;
  correoTienda?: string;
  direccionTienda?: string;
  ciudadTienda?: string;
  departamentoTienda?: string;
  fechaSolicitud?: dayjs.Dayjs | null;
  estado?: keyof typeof Estado;
  cliente?: ICliente;
}

export const defaultValue: Readonly<ITienda> = {};
