package com.uniajc.logistics.validation;
import com.uniajc.logistics.model.Pedido;
import java.util.Set;
public class ValidadorCobertura extends Validador {
 private final Set<String> destinosCubiertos;
 public ValidadorCobertura(Set<String> destinos){destinosCubiertos=Set.copyOf(destinos);}
 protected void validarRegla(Pedido p){
  if(!destinosCubiertos.contains(p.getDestino())) throw new IllegalArgumentException("Rechazado: no existe cobertura logística para "+p.getDestino()+".");
 }
}
