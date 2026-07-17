import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        System.out.println("========== REGISTRO DE ARTICULO CIENTIFICO ==========\n");

        System.out.print("Nombre del articulo: ");
        String nombre = leer.nextLine();

        System.out.print("Autor: ");
        String autor = leer.nextLine();

        System.out.print("Palabras claves: ");
        String palabras = leer.nextLine();

        System.out.print("Nombre de la publicacion: ");
        String publicacion = leer.nextLine();

        System.out.print("Año de publicacion: ");
        int anio = leer.nextInt();
        leer.nextLine();

        System.out.print("Resumen: ");
        String resumen = leer.nextLine();

        // Se utiliza el tercer constructor
        ArticuloCientifico articulo = new ArticuloCientifico(
                nombre,
                autor,
                palabras,
                publicacion,
                anio,
                resumen);

        articulo.imprimirArticulo();

        leer.close();
    }
}