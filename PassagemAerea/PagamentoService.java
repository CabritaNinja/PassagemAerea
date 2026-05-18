public class PagamentoService {
    public void processarPagamento(double valorTotalBase, String metodo, int parcelas) {
        double valorFinal = valorTotalBase;
        double diferenca = 0;
        String detalhe = "";

        switch (metodo.toLowerCase()) {
            case "pix":
                diferenca = valorTotalBase * 0.10;
                valorFinal = valorTotalBase - diferenca;
                detalhe = String.format("Desconto de 10%% (- R$ %.2f)", diferenca);
                break;
            case "boleto":
                diferenca = valorTotalBase * 0.05;
                valorFinal = valorTotalBase - diferenca;
                detalhe = String.format("Desconto de 5%% (- R$ %.2f)", diferenca);
                break;
            case "credito":
                if (parcelas > 1 && parcelas <= 6) {
                    diferenca = valorTotalBase * (0.0399 * (parcelas - 1)); 
                    valorFinal = valorTotalBase + diferenca;
                    detalhe = String.format("Acréscimo de juros em %dx (+ R$ %.2f)", parcelas, diferenca);
                } else {
                    detalhe = "Sem juros à vista no crédito.";
                }
                break;
            case "debito":
            default:
                detalhe = "Valor normal sem descontos ou taxas.";
                break;
        }

        System.out.println("\n--- Resumo Financeiro ---");
        System.out.printf("Valor do Pacote Base: R$ %.2f\n", valorTotalBase);
        System.out.println("Forma de Pagamento: " + metodo.toUpperCase());
        System.out.println("Detalhe: " + detalhe);
        System.out.printf("VALOR FINAL A PAGAR: R$ %.2f\n", valorFinal);
    }
}