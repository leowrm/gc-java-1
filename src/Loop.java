import java.util.Scanner;

public class Loop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double mediaAvalicao = 0;
        double nota = 0;

        for (int i = 0; i < 3; i++) {
            System.out.println("de uma nota de 0 a 10 para o filme");
             nota = sc.nextDouble();
             mediaAvalicao += nota;
        }

        System.out.println("média de notas do filme é: " + mediaAvalicao/3);

    }
}
