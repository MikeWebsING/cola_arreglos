/*
 * Proyecto: Implementación de Cola (Queue) con Arreglos
 * Creado por: Miguel Macias
 * Fecha de Creación: 25 de julio de 2025
 * Descripción: Clase principal que demuestra la implementación de una estructura de datos de Cola utilizando un arreglo estático.
 */
package pkg23630159_08;

import java.util.*;


public class Main {
    
   

    static Scanner l = new Scanner(System.in);
    static Scanner s = new Scanner(System.in);
    static Herramienta[] Cola = new Herramienta[5];

    static int FinalCola = 0;
    static int FrenteCola = 0;
    static int Tmax = 5;

    public static void Inicializa_Cola() {
        for (int i = 0; i < Tmax; i++) {
            Cola[i] = new Herramienta();
        }
    }

    public static boolean ColaVacia() {
        return FinalCola == 0;

    }

    public static boolean ColaLlena() {
        return FinalCola == Tmax;
    }

    public static void Encolar(Herramienta x) {
        Cola[FinalCola] = x;
        FinalCola++;
    }

    public static void Reorganizar() {
        for (int i = FrenteCola; i < FinalCola; i++) {
            (Cola[i - 1]) = Cola[i];
        }
        FrenteCola = 0;
        FinalCola--;
    }

    public static void ConsultaElementosDeCola() {
        if (ColaVacia()) {
            System.out.println("Cola Vacia");
        } else {
            System.out.println("codigo \tNombre \tExistencia \tPrecio \tEspec  ");
            for (int i = FrenteCola; i < FinalCola; i++) {
                System.out.print(Cola[i].getCodigo() + "\t");
                System.out.print(Cola[i].getNombre() + "\t");
                System.out.print(Cola[i].getExistencia() + "\t");
                System.out.print(Cola[i].getPrecio() + "\t");
                System.out.println(Cola[i].getEspecificacion() + "\t");   
            }
        }
    }

    public static void Desencolar() {
        if (ColaVacia()) {
            System.out.println("Cola Vacia");           
        } else {
            System.out.println("codigo \tNombre \tExistencia \tPrecio \tEspecificaciones ");
            System.out.print(Cola[FrenteCola].getCodigo() + "\t");
            System.out.print(Cola[FrenteCola].getNombre() + "\t");
            System.out.print(Cola[FrenteCola].getExistencia() + "\t");
            System.out.print(Cola[FrenteCola].getPrecio() + "\t");
            System.out.println(Cola[FrenteCola].getEspecificacion() + "\t");
            FrenteCola++;
            Reorganizar();
        }
    }

    public static void main(String[] args) {
        Inicializa_Cola();
        int op = 0;
        while (op != 4) {

            System.out.println(" **** M  E  N  U ****  ");
            System.out.println("1. Meter (Encolar)");
            System.out.println("2. Sacar(Desencolar)");
            System.out.println("3. Mostrar elementos de cola");
            System.out.println("4. Terminar");
            op = l.nextInt();

            switch (op) {
                case 1:
                    System.out.println("Meter(Encolar) ");
                    if(ColaLlena()){
                        System.out.println("Cola llena");
                    }else{
                    Herramienta x = new Herramienta();
                    System.out.println("Codigo");
                    x.setCodigo(l.nextInt());
                    System.out.println("Nombre");
                    x.setNombre(s.nextLine());
                    System.out.println("Cantidad");
                    x.setExistencia(l.nextInt());
                    System.out.println("Precio");
                    x.setPrecio(l.nextFloat());
                    System.out.println("Especificacion");
                    x.setEspecificacion(s.nextLine());
                    Encolar(x);
                    }

                    break;
                case 2:
                    System.out.println("Sacar(Desencolar)");
                    Desencolar();

                    break;
                case 3:
                    System.out.println("Vaciar Cola");
                    ConsultaElementosDeCola();

                    break;
                case 4:
                    System.out.println("Terminar");

                    break;
            }
        }
    }
}
