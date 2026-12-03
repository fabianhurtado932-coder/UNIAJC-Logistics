package com.uniajc.logistics.model;

import com.uniajc.logistics.state.EstadoPedido;
import com.uniajc.logistics.state.Pendiente;
import com.uniajc.logistics.shipping.EstrategiaEnvio;
import com.uniajc.logistics.observer.EventoPedido;
import com.uniajc.logistics.observer.Suscriptor;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private final String id;
    private double subtotal;
    private final double pesoKg;
    private final String destino;
    private final double monto;
    private final boolean clienteConHistorial;
    private EstadoPedido estado;
    private EstrategiaEnvio estrategiaEnvio;
    private String direccion;
    private final List<Suscriptor> suscriptores = new ArrayList<>();
    private final List<String> auditoria = new ArrayList<>();

    public Pedido(String id, double subtotal, double pesoKg, String destino,
                  double monto, boolean clienteConHistorial, String direccion,
                  EstrategiaEnvio estrategiaEnvio) {
        this.id = id; this.subtotal = subtotal; this.pesoKg = pesoKg;
        this.destino = destino; this.monto = monto;
        this.clienteConHistorial = clienteConHistorial;
        this.direccion = direccion; this.estrategiaEnvio = estrategiaEnvio;
        this.estado = new Pendiente();
    }
    public String getId() { return id; }
    public double getSubtotal() { return subtotal; }
    public void aplicarDescuento(double valor) {
        if (valor < 0 || valor > subtotal) throw new IllegalArgumentException("Descuento no válido.");
        subtotal -= valor;
    }
    public void restaurarSubtotal(double valor) { subtotal = valor; }
    public boolean permiteCambiosAdministrativos() { return estado.permiteCambiosAdministrativos(); }
    public double getPesoKg() { return pesoKg; }
    public String getDestino() { return destino; }
    public double getMonto() { return monto; }
    public boolean tieneHistorial() { return clienteConHistorial; }
    public EstadoPedido getEstado() { return estado; }
    public String getNombreEstado() { return estado.nombre(); }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public void agregarSuscriptor(Suscriptor s) { suscriptores.add(s); }
    public List<String> getAuditoria() { return List.copyOf(auditoria); }
    public void registrarAuditoria(String dato) { auditoria.add(dato); }

    public void cambiarEstrategia(EstrategiaEnvio estrategia) {
        estado.verificarCambioEnvio();
        this.estrategiaEnvio = estrategia;
    }
    public double calcularEnvio() { return estrategiaEnvio.calcular(this); }
    public double calcularTotal() { return subtotal + calcularEnvio(); }

    public void cambiarEstado(EstadoPedido nuevo) {
        String anterior = estado.nombre();
        estado = nuevo;
        EventoPedido evento = new EventoPedido(id, anterior, nuevo.nombre());
        suscriptores.forEach(s -> s.actualizar(evento));
    }
    public void pagar() { estado.pagar(this); }
    public void preparar() { estado.preparar(this); }
    public void enviar() { estado.enviar(this); }
    public void entregar() { estado.entregar(this); }
    public void cancelar() { estado.cancelar(this); }
}
