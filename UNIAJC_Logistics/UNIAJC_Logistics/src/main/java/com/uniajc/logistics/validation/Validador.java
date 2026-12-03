package com.uniajc.logistics.validation;
import com.uniajc.logistics.model.Pedido;
public abstract class Validador {
 private Validador siguiente;
 public Validador enlazar(Validador siguiente){this.siguiente=siguiente;return siguiente;}
 public final void validar(Pedido pedido){
  validarRegla(pedido);
  if(siguiente!=null) siguiente.validar(pedido);
 }
 protected abstract void validarRegla(Pedido pedido);
}
