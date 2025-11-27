import java.util.Scanner;

public class atividade2 {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            // Array para armazenar as 8 notas
            double[] notas = new double[8];
            // Entrada das notas
            for (int i = 0; i < 8; i++) {
                System.out.print("Digite a nota do " + (i + 1) + "º mensal: ");
                notas[i] = scanner.nextDouble();
            }
            // Cálculo das médias bimestrais do 1º semestre
            double bimestre1 = (notas[0] + notas[1]) / 2;
            double bimestre2 = (notas[2] + notas[3]) / 2;
            double semestre1 = (bimestre1 + bimestre2) / 2;
            // Cálculo das médias bimestrais do 2º semestre
            double bimestre3 = (notas[4] + notas[5]) / 2;
            double bimestre4 = (notas[6] + notas[7]) / 2;
            double semestre2 = (bimestre3 + bimestre4) / 2;
            // Média final
            double mediaFinal = (semestre1 + semestre2) / 2;
            // Saída dos resultados
            System.out.println("\nRESULTADO FINAL");
            System.out.println("----------------------");
            System.out.printf("1º Bimestre: %.1f\n", bimestre1);
            System.out.printf("2º Bimestre: %.1f\n", bimestre2);
            System.out.printf("1º Semestre: %.1f\n", semestre1);
            System.out.println("----------------------");
            System.out.printf("3º Bimestre: %.1f\n", bimestre3);
            System.out.printf("4º Bimestre: %.1f\n", bimestre4);
            System.out.printf("2º Semestre: %.1f\n", semestre2);
            System.out.println("----------------------");
            System.out.printf("Média Final: %.1f\n", mediaFinal);
            scanner.close();
        }
    }


