public class HotelService {
    public double calcularDiarias(String tipo, int dias, int qtdPessoas) {
        double diariaBase = 200.0; // Simples
        double valorDiaria;

        switch (tipo.toLowerCase()) {
            case "executivo":
                valorDiaria = diariaBase * 1.5;
                break;
            case "suite presidencial":
                valorDiaria = (diariaBase * 1.5) * 3.0;
                break;
            case "simples":
            default:
                valorDiaria = diariaBase;
                break;
        }

        double total = valorDiaria * dias * qtdPessoas;
        System.out.printf("- Hotel: Quarto %s por %d dias para %d pessoa(s) - R$ %.2f\n", tipo, dias, qtdPessoas, total);
        return total;
    }
}