package com.uniajc.logistics.state;
import com.uniajc.logistics.model.Pedido;
public class Enviado implements EstadoPedido {
 public String nombre(){ return "Enviado"; }
 public boolean permiteCambiosAdministrativos(){ return false; }
 public void entregar(Pedido p){ p.cambiarEstado(new Entregado()); }
}
