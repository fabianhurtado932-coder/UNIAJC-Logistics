package com.uniajc.logistics.command;
import com.uniajc.logistics.model.Pedido;
public class CambiarDireccionCommand implements Comando {
 private final Pedido pedido; private final String nueva;
 private String anterior; private boolean ejecutado;
 public CambiarDireccionCommand(Pedido pedido,String nueva){this.pedido=pedido;this.nueva=nueva;}
 public void ejecutar(){
  verificarEditable();
  if(ejecutado) throw new IllegalStateException("El comando ya fue ejecutado.");
  anterior=pedido.getDireccion(); pedido.setDireccion(nueva); ejecutado=true;
 }
 public void undo(){
  verificarEditable();
  if(!ejecutado) throw new IllegalStateException("No hay cambio de dirección para deshacer.");
  pedido.setDireccion(anterior); ejecutado=false;
 }
 private void verificarEditable(){
  if(!pedido.permiteCambiosAdministrativos())
   throw new IllegalStateException("No se permiten cambios administrativos después del despacho.");
 }
}
