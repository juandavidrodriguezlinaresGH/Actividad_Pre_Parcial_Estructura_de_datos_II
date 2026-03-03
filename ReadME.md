## Actividad PreParcial Informe 

Manejo, Ordenación y Recursividad en Archivos

## Descripción General
El presente proyecto tiene como objetivo aplicar conceptos fundamentales de:

° Manejo de archivos (File Handling)

°Acceso secuencial y acceso directo

°Ordenación externa (mezcla directa y mezcla natural)

°Recursividad aplicada al procesamiento de datos

-El desarrollo se realizó en Java, utilizando estructuras básicas del lenguaje

## Parte 1: Operaciones básicas con archivos
Se emplea acceso secuencial, ya que el archivo es leído línea por línea desde el inicio hasta el final.

Debido a que el acceso secuencial es adecuado cuando:

Se necesita recorrer todos los registros.

No se requiere acceder a posiciones específicas.

El archivo no es extremadamente grande.



## Parte 2: Acceso directo a archivos 
Se implementó una función que permite al usuario ingresar un número de línea y mostrar únicamente esa línea específica del archivo.

## ¿Cuándo usar acceso secuencial y cuándo acceso directo?

## Acceso Secuencial	               Acceso Directo
Lectura completa del archivo	   Acceso a registros específicos
Procesamiento total de datos	   Consultas puntuales
Implementación simple	           Mayor eficiencia en búsquedas específicas
Bajo consumo estructural	       Requiere estructura organizada

## Parte 3: Ordenación externa

Se implementó una función para fusionar dos bloques ordenados.Este método combina dos arreglos ordenados en uno nuevo manteniendo el orden ascendente.

## Detección de corridas naturales
Se implementó una función que identifica subsecuencias crecientes dentro de un arreglo.
Ejemplo:

1 2 5 3 4 8 2

Corridas detectadas:

1 2 5
3 4 8
2

Este concepto es utilizado en el algoritmo de mezcla natural, el cual optimiza el proceso de ordenación cuando el archivo ya contiene fragmentos ordenados.

## Diferencia entre mezcla directa y mezcla natural

## Mezcla Directa	                 Mezcla Natural
Divide el archivo en bloques fijos	Detecta bloques ordenados existentes
No aprovecha orden previo	        Aprovecha orden parcial
Más iteraciones	                    Puede requerir menos pasadas
Implementación más simple	        Más eficiente en datos parcialmente ordenados

Conclusion : La mezcla natural es más eficiente cuando los datos presentan orden parcial.

## Parte 4: Recursividad aplicada
Se implementó el métodon recursivo de estudiantes con nota ≥ 90
Caso base: cuando el índice supera el tamaño de la lista.

Caso recursivo:

Se extrae la nota.

Se evalúa si es ≥ 90.

Se suma el resultado de la llamada siguiente.

## Ventajas y limitaciones de la recursividad
Cómo funciona la recursividad aquí
Procesa la línea en la posición indice.
Evalúa si la nota ≥ 90.
Llama nuevamente al método con indice + 1.
Suma el resultado.
Cuando ya no hay más líneas:
Se detiene la recursión.
Comienza el proceso de retorno acumulando resultados.

haciendo que el  código sea  matemáticamente limpio
