package dao;

import modelo.Estudiante;
import util.DbConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EstudianteDaoImpl implements EstudianteDAO{
    @Override
    public boolean insertOne(Estudiante estudiante) {

        String query = "INSERT INTO estudiantes (nombre) values (?)";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1,estudiante.getNombre());
            ps.executeQuery();
            return true;

        } catch (SQLException e) {
            System.out.println("Error al introducir un estudiante: " + e.getMessage());

        }
        return false;
    }

    @Override
    public int updateOne(Integer estudianteId, Estudiante estudiante) {

        String query = "UPDATE estudiantes SET nombre = ? where id = ?";

        try (Connection con = DbConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, estudiante.getNombre());
            ps.setInt(2,estudianteId);
            int filas = ps.executeUpdate();

            return filas;

        } catch (SQLException e) {
            System.out.println("Error al actualizar: " + e.getMessage());
        }
        return 0;
    }

    @Override
    public int deleteOne(Integer estudianteId) {

        String query = "Delete from alumnos where id = ?";
        try (Connection con = DbConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1,estudianteId);
            int filas = ps.executeUpdate();

            return filas;

        } catch (SQLException e) {
            System.out.println("Error al elimnar: " + e.getMessage());
        }
        return 0;
    }

    @Override
    public Estudiante findById(Integer estudianteId) {

        Estudiante estudiante = new Estudiante();
        String query = "SELECT * FROM estudiantes where id = ?";

        try (Connection con =  DbConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1,estudianteId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                estudiante.setId(rs.getInt("id"));
                estudiante.setNombre(rs.getString("nombre"));
            }

            return estudiante;

        } catch (SQLException e) {
            System.out.println("Error al encontrar el estudiante: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Estudiante> findAll() {

        List<Estudiante> listaEstudiantes = new ArrayList<>();
        String query = "Select *  from estudiantes";

        try (Connection con = DbConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(query)) {
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                listaEstudiantes.add(new Estudiante(id, nombre));
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return listaEstudiantes;
    }
}
