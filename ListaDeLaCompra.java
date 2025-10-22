package es.studium.Practica1;

import java.util.ArrayList;
import java.util.List;
import java.io.*;

public class ListaDeLaCompra {
    private String nombreLista;
    private List<ArticuloAComprar> articulos;

    public ListaDeLaCompra() {
        this.nombreLista = "";
        this.articulos = new ArrayList<>();
    }

    public ListaDeLaCompra(String nombreLista) {
        this.nombreLista = nombreLista;
        this.articulos = new ArrayList<>();
    }

    public String getNombreLista() {
        return nombreLista;
    }

    public void setNombreLista(String nombreLista) {
        this.nombreLista = nombreLista;
    }

    public void agregarProductoAComprar(ArticuloAComprar articulo) {
        articulos.add(articulo);
    }

    public void eliminarArticulo(String descripcionArticulo) {
        for (int i = 0; i < articulos.size(); i++) {
            if (articulos.get(i).getDescripcion().equalsIgnoreCase(descripcionArticulo)) {
                articulos.remove(i);
            }
        }
    }

    public List<ArticuloAComprar> getArticulos() {
        return articulos;
    }

    public void guardarEnArchivoTxt() {
        String nombreArchivo = nombreLista + ".txt";
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(nombreArchivo), "UTF-8"))) {
            for (int i = 0; i < articulos.size(); i++) {
                ArticuloAComprar articulo = articulos.get(i);
                writer.write(articulo.getDescripcion() + "," + articulo.getCantidad() + "," + articulo.getUnidad());
                writer.newLine();
            }
            System.out.println("Lista guardada en " + nombreArchivo);
        } catch (IOException e) {
            System.out.println("Error al guardar la lista: " + e.getMessage());
            e.printStackTrace();
        }
    }
}