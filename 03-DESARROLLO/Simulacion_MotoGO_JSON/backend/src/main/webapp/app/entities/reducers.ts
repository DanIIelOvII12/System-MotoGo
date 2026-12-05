import modeloMoto from 'app/entities/modelo-moto/modelo-moto.reducer';
import compatibilidadProducto from 'app/entities/compatibilidad-producto/compatibilidad-producto.reducer';
import tiendaCategoria from 'app/entities/tienda-categoria/tienda-categoria.reducer';
import pedido from 'app/entities/pedido/pedido.reducer';
import factura from 'app/entities/factura/factura.reducer';
import metodoPago from 'app/entities/metodo-pago/metodo-pago.reducer';
import pago from 'app/entities/pago/pago.reducer';
import vehiculo from 'app/entities/vehiculo/vehiculo.reducer';
import tipoVehiculo from 'app/entities/tipo-vehiculo/tipo-vehiculo.reducer';
import carrito from 'app/entities/carrito/carrito.reducer';
import carritoDetalle from 'app/entities/carrito-detalle/carrito-detalle.reducer';
import categoriaEspecifica from 'app/entities/categoria-especifica/categoria-especifica.reducer';
import categoriaProducto from 'app/entities/categoria-producto/categoria-producto.reducer';
import ciudad from 'app/entities/ciudad/ciudad.reducer';
import cliente from 'app/entities/cliente/cliente.reducer';
import departamento from 'app/entities/departamento/departamento.reducer';
import direccion from 'app/entities/direccion/direccion.reducer';
import marcaMoto from 'app/entities/marca-moto/marca-moto.reducer';
import producto from 'app/entities/producto/producto.reducer';
import repartidor from 'app/entities/repartidor/repartidor.reducer';
import tienda from 'app/entities/tienda/tienda.reducer';
import tiendaProducto from 'app/entities/tienda-producto/tienda-producto.reducer';
import tipoDocumento from 'app/entities/tipo-documento/tipo-documento.reducer';
/* jhipster-needle-add-reducer-import - JHipster will add reducer here */

const entitiesReducers = {
  tipoDocumento,
  repartidor,
  cliente,
  direccion,
  tienda,
  categoriaEspecifica,
  tiendaProducto,
  producto,
  categoriaProducto,
  marcaMoto,
  modeloMoto,
  compatibilidadProducto,
  tiendaCategoria,
  pedido,
  factura,
  metodoPago,
  pago,
  vehiculo,
  tipoVehiculo,
  carrito,
  carritoDetalle,
  ciudad,
  departamento,
  // jhipster-needle-add-reducer-combine - JHipster will add reducer here
};

export default entitiesReducers;
