package tarefa1java;
import java.util.Scanner;
public class MainMonolitica {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] nomes = new String[5];
        double[][] notas = new double[5][5];
        double[] medias = new double[6];
        String[] Situacoes = new String[5];

    for (int i = 0;i < 5; i++){
        System.out.println("\n === Aluno" +(i+1)+" ===");
        System.out.print("Nome: ");
            nomes[i] = scanner.nextLine();
            
            for (int j = 0; j < 3; j++) {
                System.out.print("Nota " + (j + 1) + ": ");
                notas[i][j] = scanner.nextDouble();
            }
            scanner.nextLine(); 
            
            double soma = 0;
            for (int j = 0; j < 3; j++) {
                soma += notas[i][j];
            }
            medias[i] = soma / 3;
            
            if (medias[i] >= 7.0) {
                Situacoes[i] = "Aprovado";
            } else if (medias[i] >= 5.0) {
                Situacoes[i] = "Recuperação";
            } else {
                Situacoes[i] = "Reprovado";
            }
        }
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("               RELATÓRIO FINAL");
        System.out.println("=".repeat(60));
        
        for (int i = 0; i < 5; i++) {
            System.out.println("\nAluno: " + nomes[i]);
            System.out.print("Notas: ");
            for (int j = 0; j < 3; j++) {
                System.out.print(notas[i][j]);
                if (j < 2) System.out.print(" | ");
            }
            System.out.printf("\nMédia: %.2f\n", medias[i]);
            System.out.println("Situação: " + Situacoes[i]);
            System.out.println("-".repeat(60));
        }
}


    }

