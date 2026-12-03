package com.uniajc.logistics;

import com.uniajc.logistics.model.Pedido;
import com.uniajc.logistics.shipping.*;
import com.uniajc.logistics.state.*;
import com.uniajc.logistics.validation.*;
import com.uniajc.logistics.observer.*;
import com.uniajc.logistics.command.*;
import java.util.Set;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LogisticsTest {
 private Pedido pedido() {
  return new Pedido("T-1",100000,2,"Cali",100000,true,"Dir 1",new EnvioEstandar(10000,2000));
 }
 @Test void pedidoValidoPasaCadenaCompleta() {
  Validador v=new ValidadorStock(10,2); v.enlazar(new ValidadorFraude(500000)).enlazar(new ValidadorCobertura(Set.of("Cali")));
  assertDoesNotThrow(()->v.validar(pedido()));
 }
 @Test void stockInsuficienteRechazaPedido() {
  Validador v=new ValidadorStock(1,2);
  assertThrows(IllegalArgumentException.class,()->v.validar(pedido()));
 }
 @Test void fraudeRechazaMontoAltoSinHistorial() {
  Pedido p=new Pedido("T-2",900000,2,"Cali",900000,false,"Dir",new RetiroPunto());
  assertThrows(IllegalArgumentException.class,()->new ValidadorFraude(500000).validar(p));
 }
 @Test void destinoSinCoberturaRechazaPedido() {
  assertThrows(IllegalArgumentException.class,()->new ValidadorCobertura(Set.of("Bogota")).validar(pedido()));
 }
 @Test void noPermitePrepararAntesDePagar() {
  assertThrows(IllegalStateException.class,()->pedido().preparar());
 }
 @Test void noPermiteCancelarPedidoEnviado() {
  Pedido p=pedido(); p.pagar(); p.preparar(); p.enviar();
  assertThrows(IllegalStateException.class,p::cancelar);
 }
 @Test void entregadoEsEstadoTerminal() {
  Pedido p=pedido(); p.pagar(); p.preparar(); p.enviar(); p.entregar();
  assertThrows(IllegalStateException.class,p::cancelar);
 }
 @Test void estrategiaSePuedeCambiarAntesDelPago() {
  Pedido p=pedido(); p.cambiarEstrategia(new EnvioExpress(10000));
  assertEquals(18000,p.calcularEnvio(),0.001);
 }
 @Test void estrategiaNoSePuedeCambiarDespuesDelPago() {
  Pedido p=pedido(); p.pagar();
  assertThrows(IllegalStateException.class,()->p.cambiarEstrategia(new RetiroPunto()));
 }
 @Test void observerRecibeTransicionDeEstado() {
  Pedido p=pedido(); final String[] estado={""};
  p.agregarSuscriptor(e->estado[0]=e.estadoNuevo()); p.pagar();
  assertEquals("Pagado",estado[0]);
 }
 @Test void comandoPermiteDeshacerCambioDireccion() {
  Pedido p=pedido(); Comando c=new CambiarDireccionCommand(p,"Nueva");
  c.ejecutar(); assertEquals("Nueva",p.getDireccion());
  c.undo(); assertEquals("Dir 1",p.getDireccion());
 }
 @Test void comandoNoPermiteCambiosTrasEnvio() {
  Pedido p=pedido(); p.pagar(); p.preparar(); p.enviar();
  Comando c=new CambiarDireccionCommand(p,"Nueva");
  assertThrows(IllegalStateException.class,c::ejecutar);
 }
}
