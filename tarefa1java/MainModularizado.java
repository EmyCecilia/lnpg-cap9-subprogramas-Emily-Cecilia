package tarefa1java;

import java.util.Scanner;


public class MainModularizado {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        final int NUMERO_ALUNOS = 5;
        final int NUMERO_NOTAS = 3;

        String[] nomes = new String[NUMERO_ALUNOS];
        double[][] notas = new double[NUMERO_ALUNOS][NUMERO_NOTAS];
        double[] medias = new double[NUMERO_ALUNOS];
        String[] situacoes = new String[NUMERO_ALUNOS];

        lerDadosAlunos(nomes, notas, NUMERO_ALUNOS, NUMERO_NOTAS);
        calcularMedias(notas, medias, NUMERO_ALUNOS, NUMERO_NOTAS);
        determinarSituacoes(medias, situacoes, NUMERO_ALUNOS);
        imprimirRelatorio(nomes, notas, medias, situacoes, NUMERO_ALUNOS, NUMERO_NOTAS);

        scanner.close();
    }

    
    private static void lerDadosAlunos(String[] nomes, double[][] notas,
            int numAlunos, int numNotas) {
        for (int i = 0; i < numAlunos; i++) {
            System.out.println("\n=== Aluno " + (i + 1) + " ===");
            nomes[i] = lerNomeAluno();
            lerNotasAluno(notas[i], numNotas);
        }
    }

 
    private static String lerNomeAluno() {
        System.out.print("Nome: ");
        return scanner.nextLine();
    }

  
    private static void lerNotasAluno(double[] notas, int quantidade) {
        for (int i = 0; i < quantidade; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }
        scanner.nextLine(); 
    }

    
    private static void calcularMedias(double[][] notas, double[] medias,
            int numAlunos, int numNotas) {
        for (int i = 0; i < numAlunos; i++) {
            medias[i] = calcularMedia(notas[i], numNotas);
        }
    }

   
    private static double calcularMedia(double[] notas, int quantidade) {
        double soma = 0;
        for (int i = 0; i < quantidade; i++) {
            soma += notas[i];
        }
        return soma / quantidade;
    }

    private static void determinarSituacoes(double[] medias, String[] situacoes,
            int numAlunos) {
        for (int i = 0; i < numAlunos; i++) {
            situacoes[i] = determinarSituacao(medias[i]);
        }
    }

   
    private static String determinarSituacao(double media) {
        if (media >= 7.0) {
            return "Aprovado";
        } else if (media >= 5.0) {
            return "Recuperação";
        } else {
            return "Reprovado";
        }
    }

    
    private static void imprimirRelatorio(String[] nomes, double[][] notas,
            double[] medias, String[] situacoes,
            int numAlunos, int numNotas) {
        imprimirCabecalho();

        for (int i = 0; i < numAlunos; i++) {
            imprimirDadosAluno(nomes[i], notas[i], medias[i],
                    situacoes[i], numNotas);
        }
    }

    /**
     * Imprime o cabeçalho do relatório
     */
    private static void imprimirCabecalho() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("               RELATÓRIO FINAL");
        System.out.println("=".repeat(60));
    }

    
    private static void imprimirDadosAluno(String nome, double[] notas,
            double media, String situacao,
            int numNotas) {
        System.out.println("\nAluno: " + nome);
        imprimirNotas(notas, numNotas);
        System.out.printf("Média: %.2f\n", media);
        System.out.println("Situação: " + situacao);
        System.out.println("-".repeat(60));
    }

    
    private static void imprimirNotas(double[] notas, int quantidade) {
        System.out.print("Notas: ");
        for (int i = 0; i < quantidade; i++) {
            System.out.print(notas[i]);
            if (i < quantidade - 1) {
                System.out.print(" | ");
            }
        }
        System.out.println();
    }
}