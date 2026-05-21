import java.util.Scanner;

// Clase que gestiona la captura y procesamiento de personas
public class GestionPersonas {

    private Persona[] personas;
    private Scanner sc;

    public GestionPersonas() {
        this.personas = new Persona[5];
        this.sc = new Scanner(System.in);
    }

    // b) Captura 5 personas por teclado y retorna nombre y género de cada una
    public void capturarPersonas() {
        for (int i = 0; i < 5; i++) {
            System.out.println("\n--- Persona " + (i + 1) + " ---");

            System.out.print("Nombre  : ");
            String nombre = sc.nextLine();

            System.out.print("Apellido: ");
            String apellido = sc.nextLine();

            String genero;
            do {
                System.out.print("Género (M/F): ");
                genero = sc.nextLine().trim().toUpperCase();
                if (!genero.equals("M") && !genero.equals("F")) {
                    System.out.println("  Ingrese M para Masculino o F para Femenino.");
                }
            } while (!genero.equals("M") && !genero.equals("F"));

            int edad = 0;
            boolean edadValida = false;
            while (!edadValida) {
                System.out.print("Edad    : ");
                try {
                    edad = Integer.parseInt(sc.nextLine().trim());
                    if (edad > 0) edadValida = true;
                    else System.out.println("  La edad debe ser un número positivo.");
                } catch (NumberFormatException e) {
                    System.out.println("  Ingrese un número válido.");
                }
            }

            personas[i] = new Persona(nombre, apellido, genero, edad);
        }
    }

    // b) Muestra el nombre y género de las personas capturadas
    public void mostrarNombreYGenero() {
        System.out.println("\n===== Nombre y Género de las personas capturadas =====");
        for (Persona p : personas) {
            String generoTexto = p.getGenero().equals("M") ? "Masculino" : "Femenino";
            System.out.println("  " + p.getNombre() + " " + p.getApellido() + " - " + generoTexto);
        }
    }

    // c) Retorna el promedio de edades
    public double promedioEdades() {
        int suma = 0;
        for (Persona p : personas) {
            suma += p.getEdad();
        }
        return (double) suma / personas.length;
    }

    // d) Retorna la cantidad de personas con género Masculino
    public int cantidadMasculino() {
        int count = 0;
        for (Persona p : personas) {
            if (p.getGenero().equals("M")) count++;
        }
        return count;
    }

    // e) Retorna la cantidad de personas con género Femenino
    public int cantidadFemenino() {
        int count = 0;
        for (Persona p : personas) {
            if (p.getGenero().equals("F")) count++;
        }
        return count;
    }

    public void cerrarScanner() {
        sc.close();
    }
}
