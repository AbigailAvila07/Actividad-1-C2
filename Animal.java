public class Animal {
    String nombreTipo;
    double peso;
    int edad;

    public Animal(String nombreTipo, double peso, int edad) {
        this.nombreTipo = nombreTipo;
        this.peso = peso;
        this.edad = edad;
    }
    public void imprimirDatos () {
        System.out.println("Tipo de animal: " + nombreTipo);
        System.out.println("Peso: " + peso);
        System.out.println("Edad: " +edad + " meses");
    }
}
