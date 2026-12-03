package com.uniajc.logistics.state;
import com.uniajc.logistics.model.Pedido;
public class EnPreparacion implements EstadoPedido {
 public String nombre(){ return "EnPreparacion"; }
 public void enviar(Pedido p){ p.cambiarEstado(new Enviado()); }
 public void cancelar(Pedido p){ p.cambiarEstado(new Cancelado()); }
}
