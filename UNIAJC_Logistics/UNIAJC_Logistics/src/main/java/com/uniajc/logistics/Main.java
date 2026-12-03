package com.uniajc.logistics;

import com.uniajc.logistics.model.Pedido;
import com.uniajc.logistics.shipping.*;
import com.uniajc.logistics.validation.*;
import com.uniajc.logistics.observer.*;
import com.uniajc.logistics.command.*;
import java.util.Set;

public class Main {
 public static void main(String[] args) {
  Pedido pedido = new Pedido("ORD-1001", 200000, 3.5, "Cali", 200000, true,
      "Cra 1 # 2-30", new EnvioEstandar(12000, 2500));
  pedido.agregarSuscriptor(new ClienteNotificador());
  pedido.agregarSuscriptor(new BodegaListener());
  pedido.agregarSuscriptor(new AuditoriaLogger());

  Validador cadena = new ValidadorStock(20, 2);
  cadena.enlazar(new ValidadorFraude(500000))
        .enlazar(new ValidadorCobertura(Set.of("Cali", "Bogota", "Medellin")));

  try {
   cadena.validar(pedido);
   System.out.println("Pedido validado correctamente.");
   System.out.println("Total con envío estándar: $"+pedido.calcularTotal());
   pedido.cambiarEstrategia(new EnvioExpress(12000));
   System.out.println("Total con envío express: $"+pedido.calcularTotal());
   pedido.pagar();
   pedido.preparar();
   pedido.enviar();
   pedido.entregar();
   System.out.println("Estado final: "+pedido.getNombreEstado());

   Comando cambio = new CambiarDireccionCommand(pedido, "Calle 10 # 20-30");
   // El pedido entregado no admite modificaciones, por eso el comando se demuestra en otro pedido.
  } catch (RuntimeException ex) {
   System.out.println(ex.getMessage());
  }

  Pedido demostracion = new Pedido("ORD-1002", 80000, 1, "Cali", 80000, true,
      "Direccion inicial", new RetiroPunto());
  Comando cambio = new CambiarDireccionCommand(demostracion, "Direccion nueva");
  cambio.ejecutar();
  System.out.println("Dirección actualizada: "+demostracion.getDireccion());
  cambio.undo();
  System.out.println("Dirección restaurada: "+demostracion.getDireccion());
 }
}
