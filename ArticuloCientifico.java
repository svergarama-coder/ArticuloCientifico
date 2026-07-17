public class ArticuloCientifico {

    private String nombreArticulo;
    private String autor;
    private String palabrasClaves;
    private String nombrePublicacion;
    private int anio;
    private String resumen;

    // Constructor 1
    public ArticuloCientifico(String nombreArticulo, String autor) {
        this.nombreArticulo = nombreArticulo;
        this.autor = autor;
    }

    // Constructor 2 (invoca al primero)
    public ArticuloCientifico(String nombreArticulo, String autor,
            String palabrasClaves, String nombrePublicacion, int anio) {

        this(nombreArticulo, autor);

        this.palabrasClaves = palabrasClaves;
        this.nombrePublicacion = nombrePublicacion;
        this.anio = anio;
    }

    // Constructor 3 (invoca al segundo)
    public ArticuloCientifico(String nombreArticulo, String autor,
            String palabrasClaves, String nombrePublicacion,
            int anio, String resumen) {

        this(nombreArticulo, autor, palabrasClaves, nombrePublicacion, anio);

        this.resumen = resumen;
    }

    // Método para imprimir los datos
    public void imprimirArticulo() {

        System.out.println("\n========== ARTICULO CIENTIFICO ==========");
        System.out.println("Nombre del articulo: " + nombreArticulo);
        System.out.println("Autor: " + autor);
        System.out.println("Palabras claves: " + palabrasClaves);
        System.out.println("Nombre de la publicacion: " + nombrePublicacion);
        System.out.println("Año: " + anio);
        System.out.println("Resumen: " + resumen);

    }
}