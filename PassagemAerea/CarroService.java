public class CarroService {
    public double calcularAluguel(String tipo, int dias) {
        double diariaEco = 150.0;
        double valorDiaria;

        switch (tipo.toLowerCase()) {
            case "executivo":
                valorDiaria = diariaEco * 2.0;
                break;
            case "luxo":
                valorDiaria = (diariaEco * 2.0) * 2.0;
                break;
            case "economica":
            default:
                valorDiaria = diariaEco;
                break;
        }

        double total = valorDiaria * dias;
        System.out.printf("- Carro: %s por %d dias - R$ %.2f\n", tipo, dias, total);
        return total;
    }
}