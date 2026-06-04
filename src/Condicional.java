public class Condicional {

    public static void main(String[] args) {
        boolean incluidoNoPlano = true;
        int anoDeLancamento = 2013;
        double notaDoFilme = 8.1;
        String tipoPlano = "plus";

        if (anoDeLancamento >= 2022 ){
            System.out.println("Lançamento que os clientes estao curtindo!" );
        }else{
            System.out.println("filme retro que vale a pena assistir");
        }

        if(incluidoNoPlano && tipoPlano.equals("plusgit ")){
            System.out.println("Filme liberado");
        }else{
            System.out.println("Deve pagar locaçao");
        }

    }
}
