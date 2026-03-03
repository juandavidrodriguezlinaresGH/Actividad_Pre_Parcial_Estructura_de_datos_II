/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package creararchivo;

import java.io.*;
import java.nio.file.Files;
import java.util.List;
import java.util.Scanner;
//Libreria Para la creacion de archivos txt

/**
 *
 * @author JuanDavidRodriguezLi
 */
public class preParcial {

    /*Funcion para la creacion del archivo txt , mediante la ruta de la carpeta del proyecto en caso de que el archivo 
    no exista utiliza la funcion de escribir archivo con un texto de 3 lineas por defecto en caso de que exista muestra todo su contenido 
    mediante la funcion leerArchivo   */
    public static void createNewFile() {

       
        try {
            File archivo = new File("C:\\Users\\JOHANNA\\Documents\\preParcial\\" +  "estudiantes.txt");

            if (archivo.createNewFile()) {

                
                String[] lineas = escribirTextoGenerico();
                escribirArchivo(lineas);
                System.out.println("Creado correctamente");

            } else {

                System.out.println("Archivo Exsistente");
                leerArchivo();
            }

        } catch (IOException e) {
            System.out.println("Excepcion");

        }

    }
    /*Funcion Para leer el archivo accediendo de manera secuencial a cada linea del contenido del archivo
    controlando si el archivo no existe */

    public static void leerArchivo() {

 File archivo = new File("C:\\Users\\JOHANNA\\Documents\\preParcial\\" +  "estudiantes.txt");

        if (!archivo.exists()) {
            System.out.println("El archivo no existe");
            leerArchivo();
        }
        try (BufferedReader lector = new BufferedReader(new FileReader(archivo))) {
            String linea;
            System.out.println("Contenido del archivo:");
            while ((linea = lector.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }

    }

    /*Funcion para escribir en el archivo para ello se le pasa como parametro un arreglo de cadena de texto que van a ser 
    las lineas de contenido. recorriendo con un for each y escribiendo y generando una linea para escribir  */
    public static void escribirArchivo(String[] lineas) {

        

        File archivo = new File("C:\\Users\\JOHANNA\\Documents\\preParcial\\" +  "estudiantes.txt");
        try (BufferedWriter escritor = new BufferedWriter(new FileWriter(archivo))) {
        for (String linea : lineas) {
            escritor.write(linea);
            escritor.newLine();
        }
        System.out.println("Escritura completada.");
    } catch (IOException e) {
        System.out.println("Error al escribir en el archivo: " + e.getMessage());
    }
    }
/*Funcion que contiene la cantidad de  lineas  que ingrese el usuario almacenando  un arreglo para que se retorne el contenido de este 
a la funcion escribir archivo  */
    public static String[] escribirTexto() {
        System.out.println("DIGITE SUS numero de LINEAS de contenido a escribir ");
        Scanner teclado = new Scanner(System.in);
        String texto = "";
        int numLineas=teclado.nextInt();
        String[] lineas = new String[numLineas];

        for (int i = 0; i < lineas.length; i++) {

            lineas[i] = texto = teclado.nextLine();

        }
        return lineas;
    }
/*Funcion que retorna un arreglo con tres registros genericos para usar como argumento en en la funcion escribir archivo 
en caso de que el archivo estudiantes.txt no exixta lo cree no estos registros genericos */
    public static String[] escribirTextoGenerico() {
        
       
        String[] lineas = new String[4];
        lineas[0]="Nombre,Edad,Nota";
        lineas[1]="Camilo,20,78";
        lineas[2]="Sara,22,65";
        lineas[3]="Oscar,19,90";
        
        return lineas;
    }
    
    /*Funcion para acceder a una sola linea de contenido introducida por el usuario  */
    public  static  void accesoDirecto(){
try {
    
 
File archivo = new File("C:\\Users\\JOHANNA\\Documents\\preParcial\\" +  "estudiantes.txt");

        Scanner scanner = new Scanner(System.in);
    System.out.print("Ingrese número de linea: ");
    int numeroLinea = scanner.nextInt();

    List<String> lineas = Files.readAllLines(archivo.toPath()); // se crea una lista donde se almacenan todas las lineas del archivo utilizando el metodo toPath para acceder a la ruta del archivo sin abrirlo

    if (numeroLinea > 0 && numeroLinea <= lineas.size()) { //valida el tamaño de la lista 
        System.out.println("Linea"+numeroLinea); 
        System.out.println(lineas.get(numeroLinea - 1));  // Imprime desde el indice que esta en la lista -1 para evitar confucion por la indexcacion de la lista y que se acceda al registro adecuado 
    } else {
        System.out.println("Número fuera de rango.");
    }
}
catch (Exception e) {
     System.err.println("Error leyendo el archivo: " + e.getMessage());
}

    }
    /* Funcion para fucionar dos arreglos ordenados en uno nuevo manteniendo el orden. mediante la fusion (merge)
     comparando bloque1[i] y bloque2[j]Se inserta el menor en resultado Se incrementa el índice correspondiente
    
    */

public static int[] fusionar(int[] bloque1, int[] bloque2) {
    int[] resultado = new int[bloque1.length + bloque2.length];
    int i = 0, j = 0, k = 0;

    while (i < bloque1.length && j < bloque2.length) {
        if (bloque1[i] <= bloque2[j]) {
            resultado[k++] = bloque1[i++];
        } else {
            resultado[k++] = bloque2[j++];
        }
    }

    while (i < bloque1.length) {
        resultado[k++] = bloque1[i++];
    }

    while (j < bloque2.length) {
        resultado[k++] = bloque2[j++];
    }

    return resultado;
}
/*Funcion de ordenamiento mediante (natural runs) dentro de un arreglo.  inicio marca dónde comienza la corrida actual.Se recorre el arreglo desde posición 1.
Se detecta ruptura cuando:
arreglo[i] < arreglo[i - 1] O cuando se llega al final  Se imprime desde inicio hasta i Se actualiza inicio = i*/
public static void detectarCorridas(int[] arreglo) {
    System.out.println("Corridas naturales:");

    int inicio = 0;

    for (int i = 1; i <= arreglo.length; i++) {
        if (i == arreglo.length || arreglo[i] < arreglo[i - 1]) {
            for (int j = inicio; j < i; j++) {
                System.out.print(arreglo[j] + " ");
            }
            System.out.println();
            inicio = i;
        }
    }
}
/* Funcion recursiva Para contar cuantos estudiantes tienen nota mayor a 90 obteniendo la linea actual y la nota  
Suma el resultado de la llamada siguiente*/

public static int contarNotasAltas(List<String> lineas, int indice) {

    if (indice >= lineas.size()) {
        return 0; // caso base
    }

    String[] datos = lineas.get(indice).split(",");
    int nota = Integer.parseInt(datos[2]);

    int contador = (nota >= 90) ? 1 : 0; // if con operadores terciarios paa mayor facilidad a la hora de asignar el contador 

    return contador + contarNotasAltas(lineas, indice + 1);
}

}
