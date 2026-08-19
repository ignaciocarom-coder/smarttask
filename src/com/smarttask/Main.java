package com.smarttask;

import com.smarttask.model.Tarea;
import com.smarttask.model.TareaNormal;
import com.smarttask.model.TareaUrgente;
import com.smarttask.service.GestorTareas;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GestorTareas gestor = new GestorTareas();
        boolean activo = true;

        while (activo) {
            try {
                System.out.println("1. Agregar tarea");
                System.out.println("2. Listar tareas");
                System.out.println("3. Marcar tarea como completada");
                System.out.println("4. Eliminar tarea");
                System.out.println("5. Salir");
                System.out.print("Seleccione una opcion: ");
                int opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {
                    case 1:
                        System.out.print("Nombre de la tarea: ");
                        String nombre = scanner.nextLine();
                        System.out.println("Tipo de tarea:");
                        System.out.println("1. Normal");
                        System.out.println("2. Urgente");
                        System.out.print("Seleccione el tipo: ");
                        int tipo = Integer.parseInt(scanner.nextLine());

                        if (tipo == 1) {
                            Tarea nueva = new TareaNormal(0, nombre);
                            gestor.agregarTarea(nueva);
                        } else if (tipo == 2) {
                            System.out.print("Dias limite: ");
                            int diasLimite = Integer.parseInt(scanner.nextLine());
                            Tarea nueva = new TareaUrgente(0, nombre, diasLimite);
                            gestor.agregarTarea(nueva);
                        } else {
                            System.out.println("Entrada invalida. Intente nuevamente.");
                        }
                        break;

                    case 2:
                        gestor.listarTareas();
                        break;

                    case 3:
                        System.out.print("Ingrese el ID de la tarea: ");
                        int idCompletar = Integer.parseInt(scanner.nextLine());
                        gestor.marcarComoCompletada(idCompletar);
                        break;

                    case 4:
                        System.out.print("Ingrese el ID de la tarea: ");
                        int idEliminar = Integer.parseInt(scanner.nextLine());
                        gestor.eliminarTarea(idEliminar);
                        break;

                    case 5:
                        activo = false;
                        System.out.println("Programa finalizado.");
                        break;

                    default:
                        System.out.println("Entrada invalida. Intente nuevamente.");
                        break;
                }

            } catch (Exception e) {
                System.out.println("Entrada invalida. Intente nuevamente.");
            }
        }

        scanner.close();
    }
}
