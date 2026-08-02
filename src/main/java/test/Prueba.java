package test;

import dao.PacienteDao;
import modelo.Paciente;
import java.sql.Date;


public class Prueba {
	




	    public static void main(String[] args) {


	        Paciente paciente = new Paciente(
	                0,
	                "123456789",
	                "Carlos",
	                "Perez",
	                Date.valueOf("1995-05-20"),
	                "3001234567",
	                "carlos@gmail.com",
	                "Barranquilla"
	        );


	        PacienteDao dao = new PacienteDao();


	        boolean resultado = dao.buscar(paciente);


	        if(resultado) {
	            System.out.println("Paciente guardado correctamente");
	            
	        } else {
	            System.out.println("No se pudo guardar el paciente");
	        }


	    }

	
}
