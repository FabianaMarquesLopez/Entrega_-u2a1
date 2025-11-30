import java.util.Scanner;

/**
 * Clase principal que gestiona la introducción de nombres de alumnos
 * y el cálculo de notas medias.
 *
 * @author Fabiana
 * @version 1.0
 */
public class ListaAlumnos {

    /**
     * Comprueba si un texto es un número entero.
     *
     * @param texto Texto introducido por el usuario.
     * @return true si el texto es un número, false si no.
     */
    public static boolean esNumero(String texto) {
        try {
            Integer.parseInt(texto);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Pide nombres de alumnos hasta que el usuario escriba "fin".
     * No se permiten números como nombres ni que los nombres estén vacíos.
     *
     * @return Cadena con los nombres introducidos separados por comas y el total de alumnos.
     */
    public static String pedirNombres() {
        Scanner sc = new Scanner(System.in);
        String alumnos = "";
        int contador = 0;

        System.out.println("Introduce nombres de alumnos (escribe 'fin' para terminar):");
        String nombre = sc.nextLine();

        while (!nombre.equalsIgnoreCase("fin")) {

            // Aserción que comprueba que no sea un número
            assert !esNumero(nombre) : "No se pueden introducir números como nombre.";

            if (!nombre.isEmpty()) {
                if (contador == 0) {
                    alumnos = nombre;
                } else {
                    alumnos = alumnos + ", " + nombre;
                }
                contador++;
            } else {
                System.out.println("El nombre no puede estar vacío.");
            }

            nombre = sc.nextLine(); //esto hace que pida el siguiente nombre
        }

        return alumnos + " | Total: " + contador;
    }

    /**
     * Calcula la nota media de un alumno a partir de 3 notas.
     *
     * @return La media de las tres notas introducidas.
     */
    public static double calcularNotaMedia() {
        Scanner sc = new Scanner(System.in);
        double suma = 0;

        System.out.println("Introduce 3 notas del alumno:");
        for (int i = 1; i <= 3; i++) {
            System.out.print("Nota " + i + ": ");
            double nota = sc.nextDouble();

            //aserción para comprobar que la nota está en el rango válido
            assert nota >= 0 && nota <= 10 : "La nota debe estar entre 0 y 10.";

            suma += nota;
        }
        return suma / 3;
    }

    /**
     * Muestra el resumen con los nombres y el total de alumnos.
     *
     * @param resultado Cadena generada por la función pedirNombres().
     */
    public static void mostrarResumen(String resultado) {
        System.out.println("\nResumen:");
        System.out.println(resultado);
    }

    /**
     * Método principal que ejecuta el programa con menú de selección.
     *
     * @param args Argumentos de línea de comandos (no se usan).
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Introducir nombres de alumnos");
            System.out.println("2. Calcular nota media de un alumno");
            System.out.println("3. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    String resultado = pedirNombres();
                    mostrarResumen(resultado);
                    break;
                case 2:
                    double media = calcularNotaMedia();
                    System.out.println("La nota media es: " + media);
                    break;
                case 3:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 3);
        //cuando la opción no sea "salir", el bucle se repetirá incluso después de haberse completado alguna de las dos opciones
    }
}