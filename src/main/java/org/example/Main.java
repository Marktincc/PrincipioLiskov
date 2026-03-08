package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Ejemplo que no cumple con el Principio de Sustitución de Liskov:");
        Bird bird = new Ostrich();
        try {
            makeBirdFly(bird);
        } catch (UnsupportedOperationException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nEjemplo que cumple con el Principio de Sustitución de Liskov:");
        FlyingBird sparrow = new Sparrow();
        makeBirdFly(sparrow);
    }

    public static void makeBirdFly(Bird bird) {
        bird.fly();
    }
}
