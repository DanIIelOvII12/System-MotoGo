export interface ITipoVehiculo {
  id?: number;
  nomVehiculo?: string;
  activo?: boolean;
}

export const defaultValue: Readonly<ITipoVehiculo> = {
  activo: false,
};
