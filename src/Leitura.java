import java.util.Scanner;

public class Leitura {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("digite seu filme favorito: ");
        String filme = sc.nextLine();
        System.out.println("qual o ano de lançamento: ");
        int ano = sc.nextInt();
        System.out.println("de uma nota de 0 a 10 para o filme");
        double avaliacao = sc.nextDouble();
        System.out.println(filme);
        System.out.println(ano);
        System.out.println(avaliacao);


    }
}
