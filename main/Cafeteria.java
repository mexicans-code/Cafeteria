package main;

import java.util.Scanner;
import mvc.model.Orden;
import mvc.view.OrdenView;
import mvc.controller.OrdenController;
import prototype.*;
import state.*;

public class Cafeteria {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("====================================");
        System.out.println("        BIENVENIDO A LA CAFETERIA Cafemixtle
        System.out.println("====================================\n");

        System.out.print("Ingresa tu nombre: ");
        String nombre = sc.nextLine();

        Orden orden = new Orden();
        orden.setCliente(nombre);

        System.out.println("\n----------- MENU -----------");
        System.out.println("1) Cafe");
        System.out.println("2) Te");
        System.out.print("Selecciona una opcion: ");
        int opcion = sc.nextInt();
        sc.nextLine(); // limpiar buffer

        if (opcion == 1) {
            System.out.print("Con leche? (si/no): ");
            String respuesta = sc.nextLine();
            boolean leche = respuesta.equalsIgnoreCase("si");

            orden.agregarBebida(new Cafe("Americano", 20, leche));

        } else {
            System.out.print("Tipo de te: ");
            String tipo = sc.nextLine();
            orden.agregarBebida(new Te("Te", 15, tipo));
        }

        OrdenView vista = new OrdenView();
        OrdenController controller = new OrdenController(orden, vista);

        System.out.println("\n========== ORDEN ==========");
        controller.mostrar();

        controller.cambiarEstado(new EnProceso());
        System.out.println("\n====== EN PROCESO ======");
        controller.mostrar();

        controller.cambiarEstado(new Entregado());
        System.out.println("\n======== ENTREGADO ========");
        controller.mostrar();

        System.out.println("\nGracias por tu compra!");
        sc.close();
    }
}
