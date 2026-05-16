package dao;

import conexion.ConexionBD;
import modelo.Turno;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class TurnoDAO {

    ConexionBD conexionBD = new ConexionBD();

    public void insertarTurno(Turno turno) {

        String sql =
                "INSERT INTO turnos(nombre_cliente, fecha_turno, hora_turno) VALUES(?,?,?)";

        try {

            Connection conexion =
                    conexionBD.conectar();

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setString(1, turno.getNombreCliente());

            ps.setString(2, turno.getFechaTurno());

            ps.setString(3, turno.getHoraTurno());

            ps.executeUpdate();

            System.out.println("Turno insertado");

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        }
    }

    public void consultarTurnos() {

        String sql = "SELECT * FROM turnos";

        try {

            Connection conexion =
                    conexionBD.conectar();

            Statement st =
                    conexion.createStatement();

            ResultSet rs =
                    st.executeQuery(sql);

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id")
                                + " - "
                                + rs.getString("nombre_cliente")
                );
            }

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        }
    }
}