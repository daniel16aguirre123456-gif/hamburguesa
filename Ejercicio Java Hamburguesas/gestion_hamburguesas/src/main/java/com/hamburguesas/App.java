package com.hamburguesas;

import java.util.ArrayList;

public class App {

    public static void main(String[] args) {

        // 1) creamos objetos (INSTSANCIAS)

        Aprendiz ingredientes1 = new ingredientes("pan blanco", "queso", "carne","tomate","lechuga","doblecarne","contodaslassalsas","cebolla"true);
        Aprendiz ingredientes2 = new ingredientes("pan tostado", "queso", "pollo","tocino","lechuga","cebolla",false);
        Aprendiz ingredientes3 = new ingredientes("pan de color", "queso", "tomate","salchicha","papa chip","papa francesa","lechuga","salchichon"false );

        // 2) guardamos los objetos en una lista

        ArrayList<ingredientes> menu = new ArrayList<>();
        ficha.add(ingredientes1);
        ficha.add(ingredientes2);
        ficha.add(ingredientes3);

        // 3) mostramos la información de cada aprendiz usando el método presentarse()

      System.out.println("---hamburguesas");
        for(ingredientes I : menu){
            System.out.println(I.presentarse());

        }


        // 4) ejemplo de encapsulamiento: actualizar con setter
        ingredientes1.setdoblecarne(true);

        // 5) mostramos la información actualizada del aprendiz1
           System.out.println("\nactualizada:" + ingredientes1.presentarse());
    
    }

}