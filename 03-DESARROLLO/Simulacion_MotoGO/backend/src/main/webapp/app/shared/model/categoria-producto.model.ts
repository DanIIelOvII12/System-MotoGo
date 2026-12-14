import dayjs from 'dayjs';

import { Estado } from 'app/shared/model/enumerations/estado.model';

export interface ICategoriaProducto {
  id?: number;
  nombre?: string;
  descripcion?: string | null;
  estado?: keyof typeof Estado;
  fechaCreacion?: dayjs.Dayjs | null;
}

export const defaultValue: Readonly<ICategoriaProducto> = {};
