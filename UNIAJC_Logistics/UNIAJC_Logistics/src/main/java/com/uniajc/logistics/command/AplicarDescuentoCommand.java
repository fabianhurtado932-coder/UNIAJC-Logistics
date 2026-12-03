package com.uniajc.logistics.command;
import com.uniajc.logistics.model.Pedido;
public class AplicarDescuentoCommand implements Comando {
 private final Pedido pedido; private final double descuento;
 private double subtotalAnterior; private boolean ejecutado;
 public AplicarDescuentoCommand(Pedido pedido,double descuento){this.pedido=pedido;this.descuento=descuento;}
 public void ejecutar(){
  verificarEditable();
  if(ejecutado) throw new IllegalStateException("El comando ya fue ejecutado.");
  subtotalAnterior=pedido.getSubtotal();
  pedido.aplicarDescuento(descuento);
  pedido.registrarAuditoria("Descuento aplicado: "+descuento);
  ejecutado=true;
 }
 public void undo(){
  verificarEditable();
  if(!ejecutado) throw new IllegalStateException("No hay descuento para deshacer.");
  pedido.restaurarSubtotal(subtotalAnterior);
  pedido.registrarAuditoria("Descuento revertido: "+descuento);
  ejecutado=false;
 }
 private void verificarEditable(){
  if(!pedido.permiteCambiosAdministrativos())
   throw new IllegalStateException("No se permiten cambios administrativos después del despacho.");
 }
}
