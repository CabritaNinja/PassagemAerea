import java.util.List;

public class PacoteViagemFacade {
    private VooService vooService;
    private HotelService hotelService;
    private CarroService carroService;
    private PagamentoService pagamentoService;

    public PacoteViagemFacade() {
        this.vooService = new VooService();
        this.hotelService = new HotelService();
        this.carroService = new CarroService();
        this.pagamentoService = new PagamentoService();
    }

    public void fecharPacote(List<Pessoa> pessoas, List<String> assentos, 
                             String tipoQuarto, int diasHotel, 
                             String tipoCarro, int diasCarro, 
                             String metodoPagamento, int parcelas) {
        
        System.out.println("=============================================");
        System.out.println("        EMISSÃO DE PACOTE DE VIAGEM          ");
        System.out.println("=============================================");
        
        System.out.println("Dados dos Viajantes:");
        for (Pessoa p : pessoas) {
            System.out.println("- Nome: " + p.getNome() + " | CPF: " + p.getCpf());
        }

        System.out.println("\nDetalhes dos Serviços Contratados:");
        double totalBase = 0;

        for (String assento : assentos) {
            totalBase += vooService.calcularPrecoAssento(assento);
        }

        totalBase += hotelService.calcularDiarias(tipoQuarto, diasHotel, pessoas.size());

        totalBase += carroService.calcularAluguel(tipoCarro, diasCarro);

        pagamentoService.processarPagamento(totalBase, metodoPagamento, parcelas);
        
        System.out.println("=============================================\n");
    }
}