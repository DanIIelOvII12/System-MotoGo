import { ICategoriaProducto } from 'app/shared/model/categoria-producto.model';

export interface ICategoriaEspecifica {
  id?: number;
  nombre?: string;
  descripcion?: string | null;
  activo?: boolean;
  categoriaProducto?: ICategoriaProducto;
}

export const defaultValue: Readonly<ICategoriaEspecifica> = {
  activo: false,
};
