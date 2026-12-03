package com.uniajc.logistics.observer;
public class ClienteNotificador implements Suscriptor {
 public void actualizar(EventoPedido e){System.out.println("[CLIENTE] Pedido "+e.pedidoId()+" ahora está: "+e.estadoNuevo());}
}
