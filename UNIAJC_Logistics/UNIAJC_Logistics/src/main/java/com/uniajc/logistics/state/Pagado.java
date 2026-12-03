package com.uniajc.logistics.state;
import com.uniajc.logistics.model.Pedido;
public class Pagado implements EstadoPedido {
 public String nombre(){ return "Pagado"; }
 public void preparar(Pedido p){ p.cambiarEstado(new EnPreparacion()); }
 public void cancelar(Pedido p){ p.cambiarEstado(new Cancelado()); }
}
