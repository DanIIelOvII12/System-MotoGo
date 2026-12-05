import { Estado } from 'app/shared/model/enumerations/estado.model';

export interface ITipoDocumento {
  id?: number;
  nombre?: string;
  abreviatura?: string;
  estado?: keyof typeof Estado;
}

export const defaultValue: Readonly<ITipoDocumento> = {};
