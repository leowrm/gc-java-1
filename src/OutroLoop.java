import java.util.Scanner;

public class OutroLoop {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double mediaAvalicao = 0;
        double nota = 0;
        int totalNotas = 0;

        while(nota != -1) {
            System.out.println("de uma nota de 0 a 10 para o filme ou - 1 para encerrar: ");
            nota = sc.nextDouble();
            if (nota != -1) {
                mediaAvalicao += nota;
                totalNotas++;

            }
        }
        System.out.println("média de notas do filme é: " + mediaAvalicao / totalNotas);

    }
}