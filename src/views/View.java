package views;

import java.util.Scanner;
import models.Person;

public class View {

    private Scanner sc = new Scanner(System.in);

    public int showMenu() {
        System.out.println("Menu");
        System.out.println("1. Ingresar personas");
        System.out.println("2. Agregar una persona");
        System.out.println("3. Ordenar personas");
        System.out.println("4. Buscar persona");
        System.out.println("5. Mostrar personas");
        System.out.println("0. Salir");
        System.out.print("Opción: ");
        return sc.nextInt();
    }

    public Person inputPerson() {
        sc.nextLine();
        System.out.print("Nombre: ");
        String name = sc.nextLine();
        System.out.print("Edad: ");
        int age = sc.nextInt();
        return new Person(name, age);
    }

    public int selectSortingMethod() {
        System.out.println("\n--- MÉTODOS DE ORDENAMIENTO ---");
        System.out.println("1. Burbuja por nombre");
        System.out.println("2. Selección descendente por nombre");
        System.out.println("3. Inserción por edad");
        System.out.println("4. Inserción por nombre");
        System.out.print("Opción: ");
        return sc.nextInt();
    }

    public int selectSearchCriterion() {
        System.out.println("\n--- BÚSQUEDA BINARIA ---");
        System.out.println("1. Buscar por nombre");
        System.out.println("2. Buscar por edad");
        System.out.print("Opción: ");
        return sc.nextInt();
    }

    public String inputName() {
        sc.nextLine();
        System.out.print("Nombre a buscar: ");
        return sc.nextLine();
    }

    public int inputAge() {
        System.out.print("Edad a buscar: ");
        return sc.nextInt();
    }

    public void displayPersons(Person[] persons) {
        System.out.println("\n--- LISTA ---");
        for (Person p : persons) {
            if (p != null)
                System.out.println(p);
        }
    }

    public void displaySearchResult(Person p) {
        if (p == null) {
            System.out.println("No encontrado.");
        } else {
            System.out.println("Encontrado: " + p);
        }
    }
}
