public class exercicio3 {
    public static void main(String[] args) { System.out.println("Hello and welcome!");
        int valorOriginal = 80;
        double valorDobro = valorOriginal + 0.75;

        int valorFinal = (int) valorDobro;
        System.out.println("Valor inteiro : " + valorOriginal);
        System.out.println("Valor da double (com o decimal): " + valorDobro);
        System.out.println("Valor final (depois do casting): " + valorFinal);

    }
}
