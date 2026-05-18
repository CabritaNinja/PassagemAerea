public class VooService {
    public double calcularPrecoAssento(String assento) {
        int fileira = Integer.parseInt(assento.substring(0, assento.length() - 1));
        char letra = assento.charAt(assento.length() - 1);
        
        double precoBaseEconomica = 500.0;
        double preco;
        String classe;

        if (fileira >= 1 && fileira <= 3) {
            classe = "1a Classe";
            double precoExecutiva = precoBaseEconomica + (precoBaseEconomica * 2.5); // 250% a mais
            preco = precoExecutiva + (precoExecutiva * 1.5); // 150% a mais que executiva
        } else if (fileira >= 4 && fileira <= 8) {
            classe = "Classe Executiva";
            preco = precoBaseEconomica + (precoBaseEconomica * 2.5);
        } else {
            classe = "Classe Econômica";
            preco = precoBaseEconomica;
        }

        String posicao = getPosicaoAssento(letra);
        System.out.printf("- Voo: Assento %s (%s, %s) - R$ %.2f\n", assento, classe, posicao, preco);
        return preco;
    }

    private String getPosicaoAssento(char letra) {
        if (letra == 'A' || letra == 'F') return "Janela";
        if (letra == 'B' || letra == 'E') return "Meio";
        return "Corredor";
    }
}