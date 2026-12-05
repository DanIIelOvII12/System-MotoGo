export interface IDepartamento {
  id?: number;
  nombreDepartamento?: string;
  capital?: string | null;
}

export const defaultValue: Readonly<IDepartamento> = {};
