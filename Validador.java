import java.util.Scanner;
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
                    continue;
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
                System.out.print("digite um número de 0 a 5 no campo: ");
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
                        continue;
                    }
                }
                else {
                    System.out.print("digite apenas números de 0 a 5: ");
                }
            }
            catch (NumberFormatException e) {
                System.out.print("digite apenas números de 0 a 5: ");
            }
        }
        return valor;
    }

    // validador de número decimal positivo, validando entrada vazia
    public static double lerdecimal(Scanner Scan) {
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
                    continue;
                }   
            } 
            catch (NumberFormatException e) {
                System.out.print("digite apenas números: ");
            }
        }
        return valor;
    }

    //validador de enterada vazia
    public static String lerTexto(Scanner Scan) {
        boolean valido = false;
        String texto = "";

        while (!valido) {
            String entrada = Scan.nextLine();

            if (entrada.trim().isEmpty()) {
                System.out.print("digite algo no campo: ");
                continue;
            }

            texto = entrada;
            valido = true;
        }
        return texto;
    }
}
