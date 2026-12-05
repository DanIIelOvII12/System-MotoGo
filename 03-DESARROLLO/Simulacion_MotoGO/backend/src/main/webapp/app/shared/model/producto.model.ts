import { ICategoriaEspecifica } from 'app/shared/model/categoria-especifica.model';

export interface IProducto {
  id?: number;
  nombre?: string;
  referencia?: string;
  marca?: string;
  descripcion?: string | null;
  categoriaEspecifica?: ICategoriaEspecifica;
}

export const defaultValue: Readonly<IProducto> = {};
