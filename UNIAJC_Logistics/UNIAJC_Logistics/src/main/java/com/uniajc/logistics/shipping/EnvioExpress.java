package com.uniajc.logistics.shipping;
import com.uniajc.logistics.model.Pedido;
public class EnvioExpress implements EstrategiaEnvio {
 private final double tarifaBase;
 public EnvioExpress(double tarifaBase){this.tarifaBase=tarifaBase;}
 public double calcular(Pedido p){return tarifaBase*1.8;}
}
