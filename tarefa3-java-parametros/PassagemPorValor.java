public class PassagemPorValor {

    
    public static void alterarNumero(int x) {
        System.out.println("\n--- Dentro do método alterarNumero() ---");
        System.out.println("Valor de x ANTES da alteração: " + x);

        x = x * 2;

        System.out.println("Valor de x DEPOIS da alteração: " + x);
        System.out.println("(Esta é uma CÓPIA local, não o valor original!)");
    }

    public static void main(String[] args) {
        int numero = 10;

        System.out.println("=== DEMONSTRAÇÃO: PASSAGEM POR VALOR ===\n");
        System.out.println("Valor ANTES de chamar o método: " + numero);

        alterarNumero(numero);

        System.out.println("\n--- De volta ao método main() ---");
        System.out.println("Valor DEPOIS de chamar o método: " + numero);

        System.out.println("\n=== CONCLUSÃO ===");
        System.out.println("O valor original NÃO foi alterado!");
        System.out.println("Isso prova que Java passa tipos primitivos por VALOR.");

        System.out.println("\n\n=== DEMONSTRAÇÃO ADICIONAL ===");
        demonstracaoMultipla();
    }

   
    public static void demonstracaoMultipla() {
        int a = 5;
        int b = 15;
        int c = 25;

        System.out.println("\nValores ORIGINAIS:");
        System.out.println("a = " + a + ", b = " + b + ", c = " + c);

        tentatarDobrar(a);
        tentatarDobrar(b);
        tentatarDobrar(c);

        System.out.println("\nValores APÓS as chamadas:");
        System.out.println("a = " + a + ", b = " + b + ", c = " + c);
        System.out.println("\nNenhum valor mudou! Todos mantiveram seus valores originais.");
    }

    public static void tentatarDobrar(int valor) {
        valor = valor * 2;
    }
}

