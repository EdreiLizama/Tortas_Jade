package com.torteria;

import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private static final int MIN_TORTAS_DESCUENTO = 3;
    private static final double MIN_SUBTOTAL_DESCUENTO = 150.0;
    private static final double PORCENTAJE_DESCUENTO = 0.10; // 10%

    private static class ItemPedido {
        final Torta torta;
        final int cantidad;

        ItemPedido(Torta torta, int cantidad) {
            this.torta = torta;
            this.cantidad = cantidad;
        }

        double getSubtotal() {
            return torta.getPrecio() * cantidad;
        }
    }

    private final String cliente;
    private final List<ItemPedido> items;

    public Pedido(String cliente) {
        this.cliente = cliente;
        this.items = new ArrayList<>();
    }

    public boolean agregarTorta(Torta torta, int cantidad) {
        if (torta == null || !torta.isDisponible() || cantidad <= 0) {
            return false;
        }
        items.add(new ItemPedido(torta, cantidad));
        return true;
    }

    public int getTotalTortas() {
        int totalTortas = 0;
        for (ItemPedido item : items) {
            totalTortas += item.cantidad;
        }
        return totalTortas;
    }

    public double calcularSubtotal() {
        double subtotal = 0.0;
        for (ItemPedido item : items) {
            subtotal += item.getSubtotal();
        }
        return subtotal;
    }

    public boolean aplicaDescuentoAutomatico() {
        return getTotalTortas() >= MIN_TORTAS_DESCUENTO
                || calcularSubtotal() >= MIN_SUBTOTAL_DESCUENTO;
    }

    public double calcularDescuento() {
        if (!aplicaDescuentoAutomatico()) {
            return 0.0;
        }
        return calcularSubtotal() * PORCENTAJE_DESCUENTO;
    }

    public double calcularTotal() {
        return calcularSubtotal() - calcularDescuento();
    }

    public String generarTicket() {
        double subtotal = calcularSubtotal();
        double descuento = calcularDescuento();
        double total = calcularTotal();

        StringBuilder sb = new StringBuilder();
        sb.append("========================================\n");
        sb.append("         TORTERÍA EL BUEN SABOR         \n");
        sb.append("========================================\n");
        sb.append("Cliente: ").append(cliente).append("\n");
        sb.append("----------------------------------------\n");

        for (ItemPedido item : items) {
            sb.append(String.format("%dx %s - $%.2f%n",
                    item.cantidad, item.torta.getNombre(), item.getSubtotal()));
        }

        sb.append("----------------------------------------\n");
        sb.append(String.format("SUBTOTAL:  $%.2f MXN%n", subtotal));
        if (descuento > 0.0) {
            sb.append(String.format("DESCUENTO (10%%): -$%.2f MXN%n", descuento));
        }
        sb.append(String.format("TOTAL A PAGAR: $%.2f MXN%n", total));
        sb.append("========================================");
        return sb.toString();
    }
}