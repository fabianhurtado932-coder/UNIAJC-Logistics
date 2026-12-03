package com.uniajc.logistics.validation;
import com.uniajc.logistics.model.Pedido;
public class ValidadorFraude extends Validador {
 private final double umbral;
 public ValidadorFraude(double umbral){this.umbral=umbral;}
 protected void validarRegla(Pedido p){
  if(p.getMonto()>umbral && !p.tieneHistorial()) throw new IllegalArgumentException("Rechazado: monto sospechoso y cliente sin historial.");
 }
}
