public class exercicio9 {
    public static void main(String[] args) { System.out.println("Hello and welcome!");
        String senha = "Senha@2026!";
        int criterios = 0;
        if (senha.length() >= 8){
            criterios++;
        }
        // ".*[A-Z].*" - OK
        // ".*[a-z].*" - OK
        // ".*[0-9].*" -> digitos
        // ".*[!@#$%&].*" -> caracteres especiais
        if (senha.matches(".*[A-Z].*")) {
            criterios++;
        }
        if (senha.matches(".*[a-z].*")){
            criterios++;
        }
        if (senha.matches(".*[!@#$%^&*(),.?1326:{}|<>].*]")) {
            criterios++;
        }
        String classificacao;
        if (criterios >= 4) {
            classificacao = "Forte";
        } else if (criterios >= 2) {
            classificacao = "Média";

        } else {
            classificacao = "Fraca";
        }
        System.out.println("Senha: "+ senha);
        System.out.println("Classificação: " + classificacao + "(" + criterios + "critérios atendidos)");


    }

    }
