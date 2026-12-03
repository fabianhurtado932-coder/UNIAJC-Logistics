package com.uniajc.logistics.state;

import com.uniajc.logistics.model.Pedido;

public interface EstadoPedido {
    String nombre();
    default boolean permiteCambiosAdministrativos() { return true; }
    default void pagar(Pedido pedido) { throw new IllegalStateException("No se puede pagar desde " + nombre()); }
    default void preparar(Pedido pedido) { throw new IllegalStateException("No se puede preparar desde " + nombre()); }
    default void enviar(Pedido pedido) { throw new IllegalStateException("No se puede enviar desde " + nombre()); }
    default void entregar(Pedido pedido) { throw new IllegalStateException("No se puede entregar desde " + nombre()); }
    default void cancelar(Pedido pedido) { throw new IllegalStateException("No se puede cancelar desde " + nombre()); }
    default void verificarCambioEnvio() {
        throw new IllegalStateException("La modalidad de envío solo puede cambiarse antes del pago");
    }
}
