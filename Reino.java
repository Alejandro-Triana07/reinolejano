import java.util.Scanner;

public class Reino {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("bienvenido aventurero a nuestro reino lejano");
        System.out.println("vamos es la hora de crear un personaje");
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Edad: ");
        int edad = sc.nextInt();
        sc.nextLine();
        System.out.println("elige tu tipo de personaje: ");
        System.out.println("1. Guerrero");
        System.out.println("2. Arquero");
        System.out.println("3. Explorador");
        int opcion = sc.nextInt();
        sc.nextLine();

        Personaje p;
        if (opcion == 1) {
            p = new Guerrero(nombre, edad);
        } else if (opcion == 2) {
            p = new Arquero(nombre, edad);
        } else {
            p = new Explorador(nombre, edad);
        }

        System.out.println("mostrando las habilidades de tu personaje");
        p.accion();

        sc.close();
    }
}
