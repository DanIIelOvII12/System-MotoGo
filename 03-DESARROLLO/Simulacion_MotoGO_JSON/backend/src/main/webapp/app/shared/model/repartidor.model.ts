import dayjs from 'dayjs';

import { ICliente } from 'app/shared/model/cliente.model';
import { Estado } from 'app/shared/model/enumerations/estado.model';

export interface IRepartidor {
  id?: number;
  numLicencia?: string;
  fechaExpedicionLicencia?: dayjs.Dayjs;
  fechaVencimientoLicencia?: dayjs.Dayjs;
  licenciaUrlContentType?: string;
  licenciaUrl?: string;
  fechaSolicitud?: dayjs.Dayjs | null;
  fechaAprobacion?: dayjs.Dayjs | null;
  estado?: keyof typeof Estado;
  observacion?: string | null;
  cliente?: ICliente;
}

export const defaultValue: Readonly<IRepartidor> = {};
