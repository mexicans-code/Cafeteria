package main;

import prototype.Cafe;
import prototype.*;

public class Cafeteria {

    public static void main(String[] args) {

        Cafe cafeOriginal = new Cafe("Cafe Original", 10.0, false);
        Te teOriginal = new Te("Té Original", 15.0, "Té negro");

        Cafe cafeClonado = (Cafe) cafeOriginal.clonar();
        cafeClonado.setConLeche(true);
        cafeClonado.setPrecio(20);

        Te teClonado = (Te) teOriginal.clonar();
        teClonado.setTipoTe("Té verde");

        System.out.println(cafeOriginal);
        System.out.println(cafeClonado);
        System.out.println(teOriginal);
        System.out.println(teClonado);
    }
}