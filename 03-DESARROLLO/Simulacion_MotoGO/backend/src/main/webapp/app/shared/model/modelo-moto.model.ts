import { IMarcaMoto } from 'app/shared/model/marca-moto.model';

export interface IModeloMoto {
  id?: number;
  nombreModelo?: string;
  cilindraje?: number;
  marcaMoto?: IMarcaMoto;
}

export const defaultValue: Readonly<IModeloMoto> = {};
