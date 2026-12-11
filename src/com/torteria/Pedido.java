package com.torteria;

import java.util.ArrayList;
import java.util.List;

public class Pedido {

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

    public double calcularTotal() {
        double total = 0.0;
        for (ItemPedido item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    public String generarTicket() {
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
        sb.append(String.format("TOTAL A PAGAR: $%.2f MXN%n", calcularTotal()));
        sb.append("========================================");
        return sb.toString();
    }
}
