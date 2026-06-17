public class Planta {

    String especie;
    double altura;
    int edadMeses;

    public Planta(String especie, double altura, int edadMeses) {
        this.especie = especie;
        this.altura = altura;
        this.edadMeses = edadMeses;
    }

    public void datosPlanta() {
        System.out.println("Especie: " + especie);
        System.out.println("Altura: " + altura + " centimetros");
        System.out.println("Edad: " + edadMeses + " meses");
    }
}
