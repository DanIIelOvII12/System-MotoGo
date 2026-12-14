import { IModeloMoto } from 'app/shared/model/modelo-moto.model';
import { IProducto } from 'app/shared/model/producto.model';

export interface ICompatibilidadProducto {
  id?: number;
  producto?: IProducto;
  modeloMoto?: IModeloMoto;
}

export const defaultValue: Readonly<ICompatibilidadProducto> = {};
