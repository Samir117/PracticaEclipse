package controlador;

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
}
