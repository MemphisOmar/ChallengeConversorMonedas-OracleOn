import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean activo = true;

        System.out.println("*".repeat(60));
        System.out.println("Sea bienvenido/a al Conversor de Moneda =]");
        System.out.println();

        while (activo) {
            mostrarMenu();

            int opcion = obtenerOpcion(scanner);

            switch (opcion) {
                case 1:
                    realizarConversion(scanner, "USD", "ARS", "Dólar", "Peso argentino");
                    break;
                case 2:
                    realizarConversion(scanner, "ARS", "USD", "Peso argentino", "Dólar");
                    break;
                case 3:
                    realizarConversion(scanner, "USD", "BRL", "Dólar", "Real brasileño");
                    break;
                case 4:
                    realizarConversion(scanner, "BRL", "USD", "Real brasileño", "Dólar");
                    break;
                case 5:
                    realizarConversion(scanner, "USD", "COP", "Dólar", "Peso colombiano");
                    break;
                case 6:
                    realizarConversion(scanner, "COP", "USD", "Peso colombiano", "Dólar");
                    break;
                case 7:
                    activo = false;
                    System.out.println("*".repeat(60));
                    break;
                default:
                    System.out.println("Opción no válida");
            }

            if (activo) {
                System.out.println();
            }
        }

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("1) Dólar =>> Peso argentino");
        System.out.println("2) Peso argentino =>> Dólar");
        System.out.println("3) Dólar =>> Real brasileño");
        System.out.println("4) Real brasileño =>> Dólar");
        System.out.println("5) Dólar =>> Peso colombiano");
        System.out.println("6) Peso colombiano =>> Dólar");
        System.out.println("7) Salir");
        System.out.println("Elija una opción válida:");
    }

    private static int obtenerOpcion(Scanner scanner) {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void realizarConversion(Scanner scanner, String monedaOrigen, String monedaDestino,
                                            String nombreOrigen, String nombreDestino) {
        System.out.print("Ingrese la cantidad de " + nombreOrigen + ": ");
        try {
            double cantidad = Double.parseDouble(scanner.nextLine());
            double resultado = ExchangeRateAPI.convertir(cantidad, monedaOrigen, monedaDestino);

            if (resultado > 0) {
                System.out.printf("%.2f %s = %.2f %s%n", cantidad, monedaOrigen, resultado, monedaDestino);
            } else {
                System.out.println("No se pudo realizar la conversión");
            }
        } catch (NumberFormatException e) {
            System.out.println("Cantidad inválida");
        }
    }
}
