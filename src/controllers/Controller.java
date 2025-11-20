package controllers;

import models.Person;
import views.View;

public class Controller {

    private View view;
    private SortingMethods sorter;
    private SearchMethods searcher;
    private Person[] persons = new Person[0];

    public Controller(View view, SortingMethods sorter, SearchMethods searcher) {
        this.view = view;
        this.sorter = sorter;
        this.searcher = searcher;
    }

    public void start() {
        int option;
        do {
            option = view.showMenu();
            switch (option) {
                case 1 -> inputPersons();
                case 2 -> addPersons();
                case 3 -> sortPersons();
                case 4 -> searchPerson();
                case 5 -> view.displayPersons(persons);
            }
        } while (option != 0);
    }

    public void inputPersons() {
        System.out.print("¿Cuántas personas desea ingresar? ");
        int n = new java.util.Scanner(System.in).nextInt();

        persons = new Person[n];
        for (int i = 0; i < n; i++) {
            persons[i] = view.inputPerson();
        }
    }

    public void addPersons() {
        Person newP = view.inputPerson();

        Person[] temp = new Person[persons.length + 1];
        System.arraycopy(persons, 0, temp, 0, persons.length);
        temp[persons.length] = newP;
        persons = temp;
    }

    public void sortPersons() {
        int op = view.selectSortingMethod();

        switch (op) {
            case 1 -> sorter.sortByNameWithBubble(persons);
            case 2 -> sorter.sortByNameWithSelectionDes(persons);
            case 3 -> sorter.sortByAgeWithInsertion(persons);
            case 4 -> sorter.sortByNameWithInsertion(persons);
        }
    }

    public void searchPerson() {
        int op = view.selectSearchCriterion();

        if (op == 1) {
            if (!searcher.isSortedByName(persons)) {
                System.out.println("Ordenando por nombre primero...");
                sorter.sortByNameWithInsertion(persons);
            }
            String name = view.inputName();
            Person p = searcher.binarySearchByName(persons, name);
            view.displaySearchResult(p);

        } else if (op == 2) {
            if (!searcher.isSortedByAge(persons)) {
                System.out.println("Ordenando por edad primero...");
                sorter.sortByAgeWithInsertion(persons);
            }
            int age = view.inputAge();
            Person p = searcher.binarySearchByAge(persons, age);
            view.displaySearchResult(p);
        }
    }
}
