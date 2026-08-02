package controlador;

import java.util.List;

import dao.PacienteDao;
import modelo.Paciente;

public class PacienteControlador {

	private PacienteDao dao;

	public PacienteControlador() {
		dao = new PacienteDao();
	}
	
	public boolean crearpaciente(Paciente paicente) {
		return dao.crear_user(paicente);
	}
	
	public List<Paciente> listar() {
		return dao.listar();
	}
}
