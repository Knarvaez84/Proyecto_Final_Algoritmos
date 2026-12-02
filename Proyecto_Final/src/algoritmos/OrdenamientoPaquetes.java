/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package algoritmos;

import modelo.Paquete;

/**
 *
 * @author Anderson
 */
public class OrdenamientoPaquetes {

    //metodo basico de insercion
    public static int insercion(Paquete[] datos) {
        int comparaciones = 0;

        for (int i = 1; i < datos.length; i++) {
            Paquete clave = datos[i];
            int j = i - 1;

            while (j >= 0) {
                comparaciones++;
                
                if (datos[j].getCodigo().compareTo(clave.getCodigo()) <= 0) {
                    break;
                }
                datos[j + 1] = datos[j];
                j--;
            }
            datos[j + 1] = clave;
        }
        return comparaciones;
    }

    // Metodo mas eficiente Shell sort: se elegio al ser el más sencillo pero a su vez eficiente
    // Funciona muy similar a la insercion basica pero haciendo comparaciones de datos y su sistema de saltos
    public static int shellSort(Paquete[] datos) {
        int comparaciones = 0;

        for (int salto = datos.length / 2; salto > 0; salto = salto / 2) {
            for (int i = salto; i < datos.length; i++) {
                Paquete clave = datos[i];
                int j = i - salto;

                while (j >= 0) {
                    comparaciones++;
                    if (datos[j].getCodigo().compareTo(clave.getCodigo()) <= 0) {
                        break;
                    }
                    datos[j + salto] = datos[j];
                    j = j - salto;
                }
                datos[j + salto] = clave;
            }
        }
        return comparaciones;
    }

}
