import java.util.Scanner;
import java.util.List;
public class Validador {
    //validador de número inteiro positivos, validando entrada vazia
    public static int lerInteiro(Scanner Scan) {
        boolean valido = false;
        int valor = 0;

        while (!valido) {
            String entrada = Scan.nextLine();

            if (entrada.trim().isEmpty()) {
                System.out.print("digite um número no campo: ");
                continue;
            }

            try {
                valor = Integer.parseInt(entrada.trim());
                if (valor >= 0) {
                    valido = true; 
                }
                else {
                    System.out.print("apenas números positivos são validos: ");
                }                         
            }
            catch (NumberFormatException e) {
                System.out.print("digite apenas números: ");
            }
        } 
        return valor;        
    }

    // validador de numero interio positivo, com inicio e fim validando entrada vazia
    public static int lerInteiroFinito(Scanner Scan, int inicio, int fim) {
        boolean valido = false;
        int valor = 0;

        while (!valido) {
            String entrada = Scan.nextLine();

            if (entrada.trim().isEmpty()) {
                System.out.printf("digite um número de %s a %s no campo: ", inicio, fim);
                continue;
            }

            try {
                valor = Integer.parseInt(entrada.trim());
                if (valor >= inicio && valor <= fim) {
                    if (valor >= 0) {
                        valido = true;
                    }
                    else {
                        System.out.print("apenas números positivos são validos: ");
                    }
                }
                else {
                    System.out.printf("digite um número de %s a %s no campo: ", inicio, fim);
                }
            }
            catch (NumberFormatException e) {
                System.out.printf("digite um número de %s a %s no campo: ", inicio, fim);
            }
        }
        return valor;
    }

    // validador de número decimal positivo, validando entrada vazia
    public static double lerDecimal(Scanner Scan) {
        boolean valido = false;
        double valor = 0;

        while (!valido) {
            String entrada = Scan.nextLine();

            if (entrada.trim().isEmpty()) {
                System.out.print("digite um número no campo: ");
                continue;
            }

            try {
                valor = Double.parseDouble(entrada.trim());
                if (valor >= 0) {
                    valido = true;
                }
                else {
                    System.out.print("apenas números positivos são validos: ");
                }   
            } 
            catch (NumberFormatException e) {
                System.out.print("digite apenas números: ");
            }
        }
        return valor;
    }

    //validador de texto, aceitando apenas numeros e validando entradas vazias
    public static String lerTexto(Scanner Scan) {
        boolean valido = false;
        String texto = "";

        while (!valido) {
            String entrada = Scan.nextLine().replaceAll("[^a-zA-Z]", "");

            if (entrada.trim().isEmpty()) {
                System.out.print("digite algo no campo: ");
                continue;
            }

            texto = entrada;
            valido = true;
        }
        return texto;
    }

    //validador de sim e não, retornando valor respectivo em boolean
    public static boolean lerSimOuNao(Scanner Scan) {
        List<String> sim = List.of("s", "sim");
        List<String> nao = List.of("n","nao","no");

        while (true) {
            String entrada = lerTexto(Scan).trim().toLowerCase();

            if (sim.contains(entrada)) {
                return true;
            }
            if (nao.contains(entrada)) {
                return false;
            }

            System.out.print("Digite apenas sim (S) ou não (N): ");
        }
    }
}
