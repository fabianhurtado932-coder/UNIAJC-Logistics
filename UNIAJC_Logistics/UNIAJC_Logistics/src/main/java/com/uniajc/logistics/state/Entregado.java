package com.uniajc.logistics.state;
public class Entregado implements EstadoPedido {
 public String nombre(){ return "Entregado"; }
 public boolean permiteCambiosAdministrativos(){ return false; }
}
