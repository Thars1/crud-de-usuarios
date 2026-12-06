import java.sql.*;

public class UsuarioService {
    public static void buscarUsuarios(Connection connection){
        String sql = "SELECT * FROM usuarios";

        try (
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                ResultSet resultSet = preparedStatement.executeQuery()         ){
            System.out.println("Lista de usuários");
            while (resultSet.next()){
                int id = resultSet.getInt("id");
                String nome = resultSet.getString("nome");
                String email = resultSet.getString("email");
                System.out.printf("ID: %d - Nome: %s - Email: %s"
                ,id, nome, email);
                System.out.println();
            }


        } catch (SQLException e) {
            System.out.println("Erro ao buscar usuários");
            System.out.println(e.getMessage());
            System.out.println(e.getSQLState());
            e.printStackTrace();
        }

    }

    public static  void excluirUsuario(Connection connection,String nome){
        String sql = "DELETE FROM usuarios WHERE nome = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setString(1,nome);
            int linha = preparedStatement.executeUpdate();
            if ( linha > 0){
                System.out.println("Usuário excluído com sucesso");
            }else {
                System.out.println("Usuário não excluído");
            }

        } catch  (SQLException e) {
            System.out.println("Erro ao atualizar o email do usuário");
            System.out.println(e.getMessage());
            System.out.println(e.getSQLState());
            e.printStackTrace();

        }
    }
    public static void atualizarEmailUsuario(Connection connection, String nome, String email){
        String sql =" UPDATE usuarios SET email = ? WHERE nome = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setString(1, email);
            preparedStatement.setString(2, nome);
            int linhas = preparedStatement.executeUpdate();
            if (linhas>0) {
                System.out.println("O usuário " + nome + " teve o email atualizado com sucesso");
            } else{
                System.out.println("Usuário não alterado");

            }
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar o email do usuário");
            System.out.println(e.getMessage());
            System.out.println(e.getSQLState());
            e.printStackTrace();

        }
    }

    public static void inserirUsuario(Connection connection, Usuario usuario){
        String sql = "INSERT INTO usuarios (nome,email) VALUES (?,?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)){
                preparedStatement.setString(1, usuario.getNome());
                preparedStatement.setString(2, usuario.getEmail());
                preparedStatement.executeUpdate();
            System.out.println("Usuário "+usuario.getNome()+" adicionado como sucesso");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
