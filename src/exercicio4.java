import java.util.Scanner;

public class exercicio4 {
    public static void main(String[] args) { System.out.println("Hello and welcome!");
        Scanner scanner = new Scanner(System.in);
        char letraMinuscula = scanner.next().charAt(0);
        char letraMaiuscula = Character.toUpperCase(letraMinuscula);
        boolean eVogal = letraMaiuscula == 'A' || letraMaiuscula == 'E' || letraMaiuscula == 'I' ||
                letraMaiuscula == 'O' || letraMaiuscula == 'U';
        // Outras opções
        // boolean eVogal = "AEIOU".contains(String.valueOf(letraMaiuscula));
        // boolean eVogal = String.valueOf(letraMaiuscula).matches("^[AEIOU]$");

        System.out.println("letra original: " + letraMinuscula);
        System.out.println("Letra Maiuscula: " + letraMaiuscula);
        System.out.println("é uma vogal: " + eVogal);

        scanner.close();
    }
}
