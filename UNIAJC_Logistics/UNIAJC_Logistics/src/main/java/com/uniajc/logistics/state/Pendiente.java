package com.uniajc.logistics.state;
import com.uniajc.logistics.model.Pedido;
public class Pendiente implements EstadoPedido {
 public String nombre(){ return "Pendiente"; }
 public void pagar(Pedido p){ p.cambiarEstado(new Pagado()); }
 public void cancelar(Pedido p){ p.cambiarEstado(new Cancelado()); }
 public void verificarCambioEnvio(){ }
}
