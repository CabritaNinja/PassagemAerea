import java.util.Arrays;
import java.util.List;

public class SistemaViagensDemo {
    public static void main(String[] args) {
        // Criando a nossa fachada
        PacoteViagemFacade facade = new PacoteViagemFacade();
        
        List<Pessoa> casal = Arrays.asList(
            new Pessoa("Fernando Matos", "111.222.333-44"),
            new Pessoa("Marcela Costa", "555.666.777-88")
        );
        List<String> assentosCasal = Arrays.asList("2A", "2B"); // 1a Classe

        facade.fecharPacote(casal, assentosCasal, "Suite Presidencial", 5, "Luxo", 5, "Pix", 1);


        List<Pessoa> solo = Arrays.asList(
            new Pessoa("João Silva", "999.888.777-66")
        );
        List<String> assentoSolo = Arrays.asList("15C");

        facade.fecharPacote(solo, assentoSolo, "Simples", 3, "Economica", 3, "Credito", 4);
    }
}