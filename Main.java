import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Que tipo de ser vivo quieres registrar?");
        String tipoSerVivo = teclado.nextLine();

        if (tipoSerVivo.equals("Planta") || tipoSerVivo.equals("planta")) {

            String respuesta = "";

            while (!respuesta.equals("no")) {

                System.out.println("Cuantas plantas quiere registrar?");
                int cantidad = teclado.nextInt();

                Planta[] plantas = new Planta[cantidad];

                teclado.nextLine();

                for (int i = 0; i < cantidad; i++) {
                    System.out.println("Ingrese la especie de la planta:");
                    String especie = teclado.nextLine();

                    System.out.println("Ingrese altura de la planta en centimetros:");
                    double altura = teclado.nextDouble();

                    System.out.println("Ingrese edad de la planta en meses:");
                    int edadMeses = teclado.nextInt();
                    teclado.nextLine();

                    plantas[i] = new Planta(especie, altura, edadMeses);
                }
                for (int i = 0; i < cantidad; i++) {
                    System.out.println("--- Planta "+ (i + 1) + "---");

                    plantas[i].datosPlanta();
                }
                System.out.println("\nDesea seguir registrando plantas?");
                respuesta = teclado.nextLine();
            }
        }

        else if (tipoSerVivo.equals("Animal") || tipoSerVivo.equals("animal")) {
            String respuesta = "";

            while (!respuesta.equals("no")) {

                System.out.println("Cuantos animales quiere registrar?");
                int cantidad = teclado.nextInt();

                Animal[] animales = new Animal[cantidad];

                teclado.nextLine();

                for (int i = 0; i < cantidad; i++) {
                    System.out.println("Ingrese el tipo de animal:");
                    String nombreTipo = teclado.nextLine();

                    System.out.println("Ingrese peso del animal:");
                    Double peso = teclado.nextDouble();

                    System.out.println("Ingrese la edad del aimal en meses:");
                    int edad = teclado.nextInt();
                    teclado.nextLine();

                    animales[i] = new Animal(nombreTipo, peso, edad);
                }
                for (int i = 0; i < cantidad; i++) {
                    System.out.println("---Animal " + (i + 1) + "---");
                    animales[i].imprimirDatos();
                }
                System.out.println("\nDesea seguir registrando animales?");
                respuesta = teclado.nextLine();
            }
        } else {
            System.out.println("Entrada no aceptada");
        }
        teclado.close();
    }
}