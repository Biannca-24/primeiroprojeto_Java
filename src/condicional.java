public class condicional {
    public static void main(String[] args) {
        int anoDeLancamento = 2000;
        boolean incluidoNoPlano = true;
        double notaDoFilme = 8.9;
        String tipoPlano = "plus";

        if (anoDeLancamento >= 2014){
            System.out.println("Lançamento que os clientes estão curtindo!");
        } else {
            System.out.println("Filme de ficção que vale apena assistir!");
        }

        if (incluidoNoPlano == true && tipoPlano.equals("plus")) {
            System.out.println("Filme liberado");
        } else {
            System.out.println("Deve pagar a locação");
        }
    }
}
