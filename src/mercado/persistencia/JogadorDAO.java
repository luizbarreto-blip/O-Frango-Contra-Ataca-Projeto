package mercado.persistencia;

import mercado.banco.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class JogadorDAO {

    public void salvar(String nome) {

        String sql = "INSERT INTO jogador (nome) VALUES (?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, nome);
            stmt.executeUpdate();

            System.out.println("Jogador salvo com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao salvar jogador:");
            e.printStackTrace();
        }
    }
}