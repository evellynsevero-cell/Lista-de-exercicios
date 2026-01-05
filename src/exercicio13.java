public class exercicio13 {
    public static void main(String[] args) { System.out.println("Hello and welcome!");
        int valor = 258;
        System.out.println("decomposição do valor " + valor + ":");
        int notasDe100 = valor / 100;
        valor %= 100;
        System.out.println(notasDe100 + " nota(s) de 100");
        int notasDe50 = valor / 50;
        valor %= 50;
        System.out.println(notasDe50 + " nota(s) de 50" );
        int notasDe20 = valor / 50;
        valor %= 20;
        System.out.println(notasDe20 + " nota(s) de 20");
        int notasDe10 = valor / 10;
        valor %= 10;
        System.out.println(notasDe10 + " nota(s) de 10");
        int notasDe5 = valor / 5;
        valor %= 5;
        System.out.println(notasDe5 + " nota(s) de 5 ");
        int notasDe2 = valor / 2;
        valor %= 2;
        System.out.println(notasDe2 + " nota(s) de 2 ");
        int notasDe1 = valor / 1;
        valor %= 1;
        System.out.println(notasDe1 + " nota(s) de 1");
    }
}
