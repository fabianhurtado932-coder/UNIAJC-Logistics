package com.uniajc.logistics.observer;
public record EventoPedido(String pedidoId, String estadoAnterior, String estadoNuevo) {}
