package es.studium.Practica1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaDeLaCompra lista = new ListaDeLaCompra();

        System.out.println("Elige una opción:");
        System.out.println("1 - Crear nueva lista");
        System.out.println("0 - Salir");
        System.out.print("Opción: ");
        int eleccion = Integer.parseInt(sc.nextLine()); 

        if (eleccion == 1) {
            System.out.print("Introduce el nombre de la nueva lista: ");
            lista.setNombreLista(sc.nextLine());
            System.out.println("Lista creada.");
        } else {
            sc.close();
            return;
        }

        System.out.println("Opciones disponibles:");
        System.out.println("1 - Agregar artículo");
        System.out.println("2 - Eliminar artículo");
        System.out.println("3 - Mostrar lista");
        System.out.println("0 - Guardar y salir");

        int opcion; 
        do {
            System.out.print("Pulsa el número de la opción que deseas realizar: ");
            opcion = Integer.parseInt(sc.nextLine()); 

            if (opcion == 1) {
                System.out.print("Descripción: ");
                String descripcion = sc.nextLine();
                System.out.print("Cantidad: ");
                int cantidad = Integer.parseInt(sc.nextLine());
                System.out.print("Unidad: ");
                String unidad = sc.nextLine();
                ArticuloAComprar articulo = new ArticuloAComprar(descripcion, cantidad, unidad);
                lista.agregarProductoAComprar(articulo);
                System.out.println("Artículo agregado.");
            } else if (opcion == 2) {
                System.out.print("Introduce la descripción del artículo a eliminar: ");
                String descEliminar = sc.nextLine();
                lista.eliminarArticulo(descEliminar);
                System.out.println("Artículo eliminado.");
            } else if (opcion == 3) {
                System.out.println("Lista de la compra (" + lista.getNombreLista() + "):");
                if (lista.getArticulos().isEmpty()) {
                    System.out.println("La lista está vacía.");
  
                    for (int i = 0; i < lista.getArticulos().size(); i++) {
                        ArticuloAComprar art = lista.getArticulos().get(i);
                        System.out.println(art.getDescripcion() + " (" + art.getCantidad() + " " + art.getUnidad() + ")");
                    }
                }
            } else if (opcion == 0) {
                lista.guardarEnArchivoTxt();
                System.out.println("Guardado. Saliendo...");
            } else {
                System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}