package com.uniajc.logistics.validation;
import com.uniajc.logistics.model.Pedido;
public class ValidadorStock extends Validador {
 private final int unidadesDisponibles, unidadesSolicitadas;
 public ValidadorStock(int disponibles,int solicitadas){unidadesDisponibles=disponibles;unidadesSolicitadas=solicitadas;}
 protected void validarRegla(Pedido p){
  if(unidadesDisponibles<unidadesSolicitadas) throw new IllegalArgumentException("Rechazado: inventario insuficiente.");
 }
}
