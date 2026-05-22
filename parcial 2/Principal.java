import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArbolBST arbol = new ArbolBST();

        int opcion;

        do {

            System.out.println("===========================================");
            System.out.println("  GanaderosCasanare S.A.S. – Inventario BST");
            System.out.println("===========================================");
            System.out.println("  1. Insertar un nuevo animal");
            System.out.println("  2. Modificar datos de un animal existente");
            System.out.println("  3. Consultar datos de un animal (por código)");
            System.out.println("  4. Listar inventario completo");
            System.out.println("  5. Salir");
            System.out.println("-------------------------------------------");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();

            switch (opcion) {

                // INSERTAR
                case 1:

                    System.out.print("Código: ");
                    int codigo = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Raza: ");
                    String raza = sc.nextLine();

                    System.out.print("Peso (kg): ");
                    double peso = sc.nextDouble();

                    System.out.print("Edad (meses): ");
                    int edad = sc.nextInt();

                    arbol.insertar(codigo, raza, peso, edad);

                    System.out.println("Animal registrado correctamente.");
                    break;

                // MODIFICAR
                case 2:

                    System.out.print("Código del animal: ");
                    int codModificar = sc.nextInt();

                    System.out.print("Nuevo peso: ");
                    double nuevoPeso = sc.nextDouble();

                    System.out.print("Nueva edad: ");
                    int nuevaEdad = sc.nextInt();

                    boolean modificado = arbol.modificar(
                            codModificar,
                            nuevoPeso,
                            nuevaEdad
                    );

                    if (modificado) {
                        System.out.println("Datos actualizados.");
                    } else {
                        System.out.println("Animal no encontrado.");
                    }

                    break;

                // CONSULTAR
                case 3:

                    System.out.print("Código del animal: ");
                    int codBuscar = sc.nextInt();

                    NodoAnimal animal = arbol.buscar(codBuscar);

                    if (animal != null) {

                        System.out.println("Código: "
                                + animal.getCodigoChapeta());

                        System.out.println("Raza: "
                                + animal.getRaza());

                        System.out.println("Peso: "
                                + animal.getPesoKg() + " kg");

                        System.out.println("Edad: "
                                + animal.getEdadMeses() + " meses");

                    } else {
                        System.out.println("Animal no encontrado.");
                    }

                    break;

                // LISTAR
                case 4:

                    System.out.println("=== INVENTARIO COMPLETO ===");
                    arbol.recorrerInorden();

                    break;

                // SALIR
                case 5:

                    System.out.println("Programa finalizado.");
                    break;

                // OPCIÓN INVÁLIDA
                default:

                    System.out.println("Opción inválida.");

            }

        } while (opcion != 5);

        sc.close();
    }
}
