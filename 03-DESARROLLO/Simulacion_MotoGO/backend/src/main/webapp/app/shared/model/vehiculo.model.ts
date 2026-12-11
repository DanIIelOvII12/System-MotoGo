import dayjs from 'dayjs';

import { IRepartidor } from 'app/shared/model/repartidor.model';
import { ITipoVehiculo } from 'app/shared/model/tipo-vehiculo.model';

export interface IVehiculo {
  id?: number;
  placa?: string;
  marca?: string;
  modelo?: string;
  color?: string;
  anio?: number | null;
  tarjetaPropiedadUrlContentType?: string;
  tarjetaPropiedadUrl?: string;
  soatVencimiento?: dayjs.Dayjs | null;
  mecanicoVencimiento?: dayjs.Dayjs | null;
  activo?: boolean;
  fechaRegistro?: dayjs.Dayjs | null;
  repartidor?: IRepartidor;
  tipoVehiculo?: ITipoVehiculo;
}

export const defaultValue: Readonly<IVehiculo> = {
  activo: false,
};
