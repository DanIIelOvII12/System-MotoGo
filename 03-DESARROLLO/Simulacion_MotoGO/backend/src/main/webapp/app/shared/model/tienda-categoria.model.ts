import { ICategoriaProducto } from 'app/shared/model/categoria-producto.model';
import { ITienda } from 'app/shared/model/tienda.model';

export interface ITiendaCategoria {
  id?: number;
  tienda?: ITienda;
  categoriaProducto?: ICategoriaProducto;
}

export const defaultValue: Readonly<ITiendaCategoria> = {};
