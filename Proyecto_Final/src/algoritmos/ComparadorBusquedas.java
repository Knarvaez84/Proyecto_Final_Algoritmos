/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package algoritmos;

import modelo.Paquete;

/**
 *
 * @author kembl
 */
public class ComparadorBusquedas {

    private int comparacionesRecursiva;

    //(punto 6) 
    //busqueda binaria recursiva 
    public int buscarBinariaRecursiva(Paquete[] datos, String buscado) {
        comparacionesRecursiva = 0;
        return binariaRecursiva(datos, buscado, 0, datos.length - 1);
    }

    // se llama a si mismo con la mitad del arreglo cada vez
    private int binariaRecursiva(Paquete[] datos, String buscado, int inicio, int fin) {
        // si el inicio pasa al fin ya no hay nada que buscar
        if (inicio > fin) {
            return -1;
        }

        int medio = (inicio + fin) / 2;
        comparacionesRecursiva++;
        int resultado = datos[medio].getCodigo().compareTo(buscado);

        if (resultado == 0) {
            return medio;
        } else if (resultado < 0) {
            return binariaRecursiva(datos, buscado, medio + 1, fin);
        } else {
            return binariaRecursiva(datos, buscado, inicio, medio - 1);
        }
    }

    // (punto 5)
    //compara cuantas comparaciones hace cada busqueda 
    public void comparar(Paquete[] datos, String buscado) {
        int posSec = BusquedaPaquetes.buscarSecuencial(datos, buscado);
        int compSec = BusquedaPaquetes.getComparaciones();

        // la binaria solo funciona con datos ordenados
        if (!BusquedaPaquetes.estaOrdenado(datos)) {
            System.out.println("Los datos no estan ordenados, no se puede usar busqueda binaria.");
            return;
        }

        int posBin = BusquedaPaquetes.buscarBinaria(datos, buscado);
        int compBin = BusquedaPaquetes.getComparaciones();

        int posRec = buscarBinariaRecursiva(datos, buscado);

        System.out.println("Secuencial: posicion " + posSec + ", comparaciones " + compSec);
        System.out.println("Binaria: posicion " + posBin + ", comparaciones " + compBin);
        System.out.println("Binaria recursiva: posicion " + posRec + ", comparaciones " + comparacionesRecursiva);

        if (compBin < compSec) {
            System.out.println("La binaria hizo menos comparaciones que la secuencial.");
        } else {
            System.out.println("La secuencial hizo igual o menos comparaciones que la binaria.");
        }
    }
}