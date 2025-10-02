/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package edu.ec.espoch.tarea;

public class Tarea {

    public static void main(String[] args) {
          //crear un aobjeto estudianteUno
        Estudiiantes estudianteUno= new Estudiiantes();
        
        //asigna valores alas varibales
        estudianteUno.nombre= "Narcisa";
        estudianteUno.identificacion= "2250180979";
        estudianteUno.promedio= 9.99;
        
        //imprimir datos
        System.out.println("nombre:"+estudianteUno.nombre);
        System.out.println("Identificacion:"+estudianteUno.identificacion);
        System.out.println("calificacion:"+estudianteUno.promedio);
        
        Estudiiantes estudianteDos= new Estudiiantes();
        estudianteDos.nombre= "Sonia";
        estudianteDos.identificacion="267345666";
        estudianteDos.promedio=5.90;
        System.out.println("nombre:"+estudianteDos.nombre);
        System.out.println("identificacion:"+estudianteDos.identificacion);
        System.out.println("calificacion:"+ estudianteDos.promedio);
    }
}
