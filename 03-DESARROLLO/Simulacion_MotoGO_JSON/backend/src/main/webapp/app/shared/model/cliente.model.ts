import { ITipoDocumento } from 'app/shared/model/tipo-documento.model';
import { IUser } from 'app/shared/model/user.model';

export interface ICliente {
  id?: number;
  numeroDocumento?: string;
  nombres?: string;
  apellidos?: string;
  telefono?: string;
  fotoPerfilContentType?: string | null;
  fotoPerfil?: string | null;
  activo?: boolean;
  user?: IUser;
  tipoDocumento?: ITipoDocumento;
}

export const defaultValue: Readonly<ICliente> = {
  activo: false,
};
