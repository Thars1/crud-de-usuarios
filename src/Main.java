import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    private static final String URL = "jdbc:mysql://localhost:3306/crud";
    private static final String USER = "ebac";
    private static final String PASSWORD = "ebac123";
    public static void main(String[] args) {

        try (Connection connection = DriverManager.getConnection(URL, USER,PASSWORD)){

            UsuarioService.inserirUsuario(connection, new Usuario("Naruto","naruto@ninja.com"));
            UsuarioService.inserirUsuario(connection, new Usuario("Superman","superman@hero.com"));
            UsuarioService.inserirUsuario(connection, new Usuario("Homem-Aranha","homemaranha@hero.com"));
            UsuarioService.inserirUsuario(connection, new Usuario("Amanda", "amanda@gmailcom"));
            UsuarioService.atualizarEmailUsuario(connection,"Amanda", "novoemailamanda@gmail.com");
            UsuarioService.excluirUsuario(connection,"Amanda");
            UsuarioService.buscarUsuarios(connection);

        } catch (SQLException e){
            System.out.println(e.getSQLState());
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }
}
