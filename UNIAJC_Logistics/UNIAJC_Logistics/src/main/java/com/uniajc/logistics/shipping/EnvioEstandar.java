package com.uniajc.logistics.shipping;
import com.uniajc.logistics.model.Pedido;
public class EnvioEstandar implements EstrategiaEnvio {
 private final double tarifaBase, costoPorKg;
 public EnvioEstandar(double tarifaBase, double costoPorKg){this.tarifaBase=tarifaBase;this.costoPorKg=costoPorKg;}
 public double calcular(Pedido p){return tarifaBase + costoPorKg*p.getPesoKg();}
}
