import java.util.Scanner;
import java.util.ArrayList;

public class ArenaRobot {
 public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Robot> arena = new ArrayList<>();
        ArrayList<Robot> chatarra = new ArrayList<>();

        System.out.print("¿Cuántos robots van a participar? ");
        Integer cantidad = sc.nextInt();
        while (cantidad < 2) {
            System.out.print("Debe haber al menos 2. Intenta de nuevo: ");
            cantidad = sc.nextInt();
        }
        sc.nextLine();

        for (int i = 1; i <= cantidad; i++) {
            System.out.println("Robot " + i);

            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Energía: ");
            Integer energia = sc.nextInt();

            System.out.print("Ataque: ");
            Integer ataque = sc.nextInt();
            sc.nextLine();

            arena.add(new Robot(nombre, energia, ataque));
        }

        int turno = 1;
        while (arena.size() > 1) {
            System.out.println("\n===== Turno " + turno + " =====");

            int numero = 0;
            for (Robot r : arena) {
                System.out.print(numero + ". ");
                r.mostrarEstado();
                numero++;
            }

            System.out.print("Número del robot que juega: ");
            int pos = sc.nextInt();
            if (pos < 0 || pos >= arena.size()) {
                System.out.println("Número inválido, intenta de nuevo.");
                continue;
            }
            Robot actual = arena.get(pos);

            System.out.println("1. Atacar");
            System.out.println("2. Reparar");
            System.out.print("Opción: ");
            int opcion = sc.nextInt();

            if (opcion == 1) {
                System.out.print("Número del robot a atacar: ");
                int posObjetivo = sc.nextInt();
                if (posObjetivo < 0 || posObjetivo >= arena.size()) {
                    System.out.println("Número inválido, intenta de nuevo.");
                    continue;
                }
                if (posObjetivo == pos) {
                    System.out.println("Un robot no puede atacarse a sí mismo.");
                    continue;
                }

                Robot objetivo = arena.get(posObjetivo);
                actual.atacar(objetivo);

                if (!objetivo.estaActivo()) {
                    System.out.println(objetivo.nombre + " quedó fuera de combate.");
                    arena.remove(objetivo);
                    chatarra.add(objetivo);
                }
            } else if (opcion == 2) {
                actual.reparar();
            } else {
                System.out.println("Opción inválida, intenta de nuevo.");
                continue;
            }

            turno++;
        }

        System.out.println("\nGanador: " + arena.get(0).nombre);

        System.out.println("Robots eliminados (en orden):");
        for (Robot r : chatarra) {
            System.out.println("- " + r.nombre);
        }

        System.out.println("El torneo duró " + (turno - 1) + " turnos.");
    }
}    