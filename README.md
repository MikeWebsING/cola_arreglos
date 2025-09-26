# 📚 Implementación de Cola (Queue) con Arreglos

## Objetivo del Proyecto
El objetivo principal de este proyecto es demostrar la implementación fundamental de la estructura de datos **Cola (Queue)** utilizando un **arreglo (array)** como su base de almacenamiento. Se busca ilustrar cómo las operaciones FIFO (First-In, First-Out) se gestionan eficientemente con memoria estática.

## Descripción General
Este programa de consola simula un sistema de gestión donde los elementos se procesan en el orden en que fueron añadidos, siguiendo el principio de una cola. Las operaciones disponibles reflejan las acciones típicas de una cola:
- **Encolar (Enqueue):** Agrega un nuevo elemento al final de la cola.
- **Desencolar (Dequeue):** Elimina y devuelve el elemento que se encuentra al frente de la cola, reorganizando los elementos restantes.
- **Consultar Elementos:** Muestra el contenido actual de la cola.
- **Verificar estado:** Comprueba si la cola está vacía o llena.

Este proyecto es un ejemplo claro de cómo una estructura de datos abstracta como la Cola puede ser construida sobre una estructura de datos lineal y estática como el arreglo, con la particularidad de la reorganización de elementos tras una desencolación.

## Estructura de Datos Principal
- **Cola (Queue):** Implementada sobre un arreglo de tamaño fijo. La gestión del frente y final de la cola se realiza mediante índices, y se incluye una operación de reorganización para mantener la contigüidad de los elementos tras una eliminación.
- **Arreglo (Array):** Utilizado como el contenedor subyacente para almacenar los elementos de la cola, proporcionando acceso directo y una capacidad predefinida.

## Tecnologías Utilizadas
- **Lenguaje de Programación:** Java
- **Entorno de Desarrollo:** NetBeans

## Instrucciones Básicas para Ejecutar el Proyecto
1.  Abre el proyecto en NetBeans.
2.  Compila el proyecto.
3.  Ejecuta la clase `Main.java` (que contiene el método `main`).
4.  Sigue las opciones del menú en la consola para interactuar con la implementación de la cola.