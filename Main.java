public class Main {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("        Registro de 5 Personas");
        System.out.println("========================================");

        GestionPersonas gestion = new GestionPersonas();

        // b) Capturar y mostrar nombre/género
        gestion.capturarPersonas();
        gestion.mostrarNombreYGenero();

        // c) Promedio de edades
        System.out.printf("%nPromedio de edades          : %.2f años%n", gestion.promedioEdades());

        // d) Cantidad de masculinos
        System.out.println("Personas de género Masculino: " + gestion.cantidadMasculino());

        // e) Cantidad de femeninos
        System.out.println("Personas de género Femenino : " + gestion.cantidadFemenino());

        gestion.cerrarScanner();
    }
}
