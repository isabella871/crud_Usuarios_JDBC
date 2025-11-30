package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import db.Conexion;
import model.Usuarios;

public class UsuariosRepository {

    public void insertarUsuario(Usuarios usuario){
        String sql = "INSERT INTO USUARIOS (NOMBRE, EDAD) VALUES (?, ?)";

        try (Connection connection = Conexion.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

                preparedStatement.setString(1, usuario.getNombre());
                preparedStatement.setLong(2, usuario.getEdad());

                preparedStatement.executeUpdate();

                System.out.println("Usuario insertado correctamente: " + usuario.getNombre());
        } catch (Exception e) {
            e.printStackTrace();;
        }
    }


    public void listarUsuarios(){
        String sql = "SELECT * FROM USUARIOS";

        try (Connection connection = Conexion.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery()){

                while(resultSet.next()){
                    Long id = resultSet.getLong("ID");
                    String nombre = resultSet.getString("NOMBRE");
                    Long edad = resultSet.getLong("EDAD");

                    System.out.println("Id:" + id + "  Nombre:" + nombre + "  Edad:" + edad);
                }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void editarUsuarios(Usuarios usuarios){
        String sql = "UPDATE USUARIOS SET NOMBRE = ? , EDAD = ? WHERE ID = ?";

        try (Connection connection = Conexion.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

                preparedStatement.setString(1, usuarios.getNombre());
                preparedStatement.setLong(2, usuarios.getEdad());
                preparedStatement.setLong(3, usuarios.getId());
            

                preparedStatement.executeUpdate();

                System.out.println("Usuario actualizado: Nombre: " + usuarios.getNombre() + " Edad: " + usuarios.getEdad());
        } catch (Exception e) {
            e.getStackTrace();
        }
    }

    public void eliminarUsuarios(Usuarios usuarios){
        String sql = "DELETE FROM USUARIOS WHERE ID = ?";

        
        try (Connection conneccion = Conexion.getConnection();
            PreparedStatement preparedStatement = conneccion.prepareStatement(sql)){

                preparedStatement.setLong(1, usuarios.getId());
            
                preparedStatement.executeUpdate();

                System.out.println("El usuario: " + usuarios.getId() + " ha sido eliminado");
        } catch (Exception e) {
        e.printStackTrace();
        }
    }
}
