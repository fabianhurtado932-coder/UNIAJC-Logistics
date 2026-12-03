package com.uniajc.logistics.shipping;
import com.uniajc.logistics.model.Pedido;
public class EnvioInternacional implements EstrategiaEnvio {
 private final double tarifaZona, recargoArancelario;
 public EnvioInternacional(double tarifaZona,double recargoArancelario){this.tarifaZona=tarifaZona;this.recargoArancelario=recargoArancelario;}
 public double calcular(Pedido p){return tarifaZona+recargoArancelario;}
}
