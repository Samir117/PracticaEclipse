package modelo;

import java.sql.Date;

public class Paciente {
	
	  public Paciente(int idPaciente, String cedula, String nombre, String apellido, Date fechaNacimiento, String telefono,
			String correo, String direccion) {
		super();
		this.idPaciente = idPaciente;
		this.cedula = cedula;
		this.nombre = nombre;
		this.apellido = apellido;
		this.fechaNacimiento = fechaNacimiento;
		this.telefono = telefono;
		this.correo = correo;
		this.direccion = direccion;
	}
	private int idPaciente;
	    private String cedula;
	    private String nombre;
	    private String apellido;
	    private Date fechaNacimiento;
	    private String telefono;
	    private String correo;
	    private String direccion;
	    
		public int getIdPaciente() {
			return idPaciente;
		}
		public void setIdPaciente(int idPaciente) {
			this.idPaciente = idPaciente;
		}
		public String getCedula() {
			return cedula;
		}
		public void setCedula(String cedula) {
			this.cedula = cedula;
		}
		public String getNombre() {
			return nombre;
		}
		public void setNombre(String nombre) {
			this.nombre = nombre;
		}
		public String getApellido() {
			return apellido;
		}
		public void setApellido(String apellido) {
			this.apellido = apellido;
		}
		public Date getFechaNacimiento() {
			return fechaNacimiento;
		}
		public void setFechaNacimiento(Date fechaNacimiento) {
			this.fechaNacimiento = fechaNacimiento;
		}
		public String getTelefono() {
			return telefono;
		}
		public void setTelefono(String telefono) {
			this.telefono = telefono;
		}
		public String getCorreo() {
			return correo;
		}
		public void setCorreo(String correo) {
			this.correo = correo;
		}
		public String getDireccion() {
			return direccion;
		}
		public void setDireccion(String direccion) {
			this.direccion = direccion;
		}
		@Override
		public String toString() {
			return "Modelo [idPaciente=" + idPaciente + ", cedula=" + cedula + ", nombre=" + nombre + ", apellido="
					+ apellido + ", fechaNacimiento=" + fechaNacimiento + ", telefono=" + telefono + ", correo="
					+ correo + ", direccion=" + direccion + ", getIdPaciente()=" + getIdPaciente() + ", getCedula()="
					+ getCedula() + ", getNombre()=" + getNombre() + ", getApellido()=" + getApellido()
					+ ", getFechaNacimiento()=" + getFechaNacimiento() + ", getTelefono()=" + getTelefono()
					+ ", getCorreo()=" + getCorreo() + ", getDireccion()=" + getDireccion() + ", getClass()="
					+ getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
		}
}
