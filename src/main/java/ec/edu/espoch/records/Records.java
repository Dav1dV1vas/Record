package ec.edu.espoch.records;

import ec.edu.espoch.records.newpackageRecords.Person;
import ec.edu.espoch.records.newpackageRecords.Product;

public class Records {

    public static void main(String[] args) {
        Person person = new Person("david", 25);
        System.out.println("Nombre de la persona: " + person.name());
        System.out.println("Edad de la persona: " + person.age());
        Product product = new Product("Arroz", 12);

    }
}
