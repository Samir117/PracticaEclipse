package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import conexion.Conexion;
import modelo.Paciente;

public class PacienteDao {
	Conexion conexion = new Conexion();

	public boolean crear_user(Paciente paciente) {
		try {
			Connection con = conexion.conectar();
			String sql = "INSERT INTO pacientes (cedula,nombre,apellido,fecha_nacimiento,telefono,correo,direccion) VALUES (?,?,?,?,?,?,?) ";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, paciente.getCedula());
			ps.setString(2, paciente.getNombre());
			ps.setString(3, paciente.getApellido());
			ps.setDate(4, paciente.getFechaNacimiento());
			ps.setString(5, paciente.getTelefono());
			ps.setString(6, paciente.getCorreo());
			ps.setString(7, paciente.getDireccion());

			int filas = ps.executeUpdate();

			return filas > 0;
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return false;
	}

	public List<Paciente> listar() {

		List<Paciente> lista = new ArrayList<>();
		try {
			Connection con = conexion.conectar();
			String sql = "SELECT * FROM pacientes";
			PreparedStatement ps = con.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				Paciente paciente = new Paciente(rs.getInt("id_paciente"), rs.getString("cedula"),
						rs.getString("nombre"), rs.getString("apellido"), rs.getDate("fecha_nacimiento"),
						rs.getString("telefono"), rs.getString("correo"), rs.getString("direccion"));

				lista.add(paciente);

			}

		} catch (Exception e) {
			System.out.println("error: " + e.getMessage());
		}
		return lista;
	}

	public Paciente buscar(String cedula) {
		Paciente paciente = null;
		try {
			Connection con = conexion.conectar();
			String sql = "SELECT * FROM pacientes WHERE cedula =?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, cedula);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {

				 paciente = new Paciente (rs.getInt("id_paciente"), rs.getString("cedula"),
						rs.getString("nombre"), rs.getString("apellido"), rs.getDate("fecha_nacimiento"),
						rs.getString("telefono"), rs.getString("correo"), rs.getString("direccion"));

			}

		} catch (Exception e) {
			System.out.println("error: " + e.getMessage());
		}

		return paciente;
	}

}
