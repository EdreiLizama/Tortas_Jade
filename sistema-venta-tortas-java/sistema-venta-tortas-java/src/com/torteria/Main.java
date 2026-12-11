package com.torteria;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Inventario inventario = new Inventario();

        System.out.println("Bienvenido al Sistema de Venta de Tortas");
        System.out.print("Ingresa el nombre del cliente: ");
        String nombreCliente = scanner.nextLine().trim();
        if (nombreCliente.isEmpty()) {
            nombreCliente = "Mostrador";
        }

        Pedido pedidoActual = new Pedido(nombreCliente);

        while (true) {
            mostrarMenu(inventario);
            System.out.print("\nSelecciona el número de torta (o '0' para finalizar): ");
            String opcion = scanner.nextLine().trim();

            if (opcion.equals("0")) {
                break;
            }

            int idTorta;
            try {
                idTorta = Integer.parseInt(opcion);
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingresa un número válido.");
                continue;
            }

            System.out.print("Cantidad: ");
            int cantidad;
            try {
                cantidad = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Cantidad inválida.");
                continue;
            }

            Torta tortaSeleccionada = inventario.buscarPorId(idTorta);
            if (pedidoActual.agregarTorta(tortaSeleccionada, cantidad)) {
                System.out.println("Torta agregada al pedido.");
            } else {
                System.out.println("No se pudo agregar esa torta (ID inexistente, agotada o cantidad inválida).");
            }
        }

        System.out.println("\n" + pedidoActual.generarTicket());
        scanner.close();
    }

    private static void mostrarMenu(Inventario inventario) {
        System.out.println("\n--- MENÚ DE TORTAS ---");
        for (Torta torta : inventario.obtenerTodas()) {
            String estado = torta.isDisponible() ? "Disponible" : "Agotada";
            System.out.printf("%d. %s - $%.2f (%s)%n",
                    torta.getId(), torta.getNombre(), torta.getPrecio(), estado);
        }
    }
}
