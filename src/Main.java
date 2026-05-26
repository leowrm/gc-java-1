public class Main {

    public static void main(String[] args) {
        System.out.println("Esse é o Screen Match");
        System.out.println("Filme: Carros 2");

        int anoDeLancamento = 2013;
        System.out.println("Ano de lançamento: ");
        boolean incluidoNoPlano = true;
        double notaDoFilme = 8.1;

        double mediaFilme = (9.8 + 10 + 8.9) / 3;
        System.out.println(mediaFilme);

        String sinopse;

        sinopse = """
                Filme: Carros 2
                Filme de corrida e investigação na adulteração no combustivel
                Excelente!
                ano de lançamento  
                """ + anoDeLancamento;
        System.out.println(sinopse);

        int classificacao = (int) (mediaFilme/2);
        System.out.println(classificacao);


    }
}