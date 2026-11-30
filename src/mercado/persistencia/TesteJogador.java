package mercado.persistencia;

public class TesteJogador {

    public static void main(String[] args) {

        JogadorDAO dao = new JogadorDAO();

        dao.salvar("Frango Teste");
    }
}