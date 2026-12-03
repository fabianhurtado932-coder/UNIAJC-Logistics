package com.uniajc.logistics.observer;
import java.time.LocalDateTime;
public class AuditoriaLogger implements Suscriptor {
 public void actualizar(EventoPedido e){
  System.out.println("[AUDITORIA] "+LocalDateTime.now()+" | "+e.pedidoId()+": "+e.estadoAnterior()+" -> "+e.estadoNuevo());
 }
}
