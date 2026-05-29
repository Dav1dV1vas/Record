package ec.edu.espoch.records.newpackageRecords;

public record Product(String name, int precio) {

    public Product  {
        if (precio < 0) {
            System.out.println("No se puede ingresar valores negativos");
        } else {
            System.out.println("El producto " + name + " tiene un precio de " + precio);
        }
    }
}
