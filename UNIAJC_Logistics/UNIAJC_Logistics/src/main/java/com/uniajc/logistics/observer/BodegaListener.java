package com.uniajc.logistics.observer;
public class BodegaListener implements Suscriptor {
 public void actualizar(EventoPedido e){
  if ("Pagado".equals(e.estadoNuevo())) System.out.println("[BODEGA] Generar alistamiento para "+e.pedidoId());
 }
}
