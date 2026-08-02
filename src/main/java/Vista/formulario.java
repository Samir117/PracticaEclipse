package Vista;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import controlador.PacienteControlador;
import modelo.Paciente;

import javax.swing.JTextField;
import java.awt.FlowLayout;
import java.awt.Component;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Date;
import java.util.List;
import java.awt.event.ActionEvent;
import javax.swing.JTable;

public class formulario extends JFrame {

	private PacienteControlador controlador;
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private final JTextField txtNombre = new JTextField();
	private JTextField txtCedula;
	private JTextField txtApellido;
	private JTextField txtFechaNacimiento;
	private JTextField txtTelefono;
	private JLabel lblNombre;
	private JLabel lblApellido;
	private JLabel lblFechaNacimiento;
	private JLabel lblTelefono;
	private JLabel lblNombre_4;
	private JTextField txtCorreo;
	private JTextField txtDireccion;
	private JLabel lblNombre_1;
	private JTable table;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {

		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					formulario frame = new formulario();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public formulario() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 827, 603);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		txtNombre.setBounds(205, 98, 86, 20);
		txtNombre.setAlignmentX(200.2f);
		contentPane.add(txtNombre);
		txtNombre.setColumns(10);

		txtCedula = new JTextField();
		txtCedula.setColumns(10);
		txtCedula.setAlignmentX(200.2f);
		txtCedula.setBounds(60, 98, 86, 20);
		contentPane.add(txtCedula);

		txtApellido = new JTextField();
		txtApellido.setColumns(10);
		txtApellido.setAlignmentX(200.2f);
		txtApellido.setBounds(60, 167, 86, 20);
		contentPane.add(txtApellido);

		txtFechaNacimiento = new JTextField();
		txtFechaNacimiento.setColumns(10);
		txtFechaNacimiento.setAlignmentX(200.2f);
		txtFechaNacimiento.setBounds(205, 167, 86, 20);
		contentPane.add(txtFechaNacimiento);

		txtTelefono = new JTextField();
		txtTelefono.setColumns(10);
		txtTelefono.setAlignmentX(200.2f);
		txtTelefono.setBounds(60, 241, 86, 20);
		contentPane.add(txtTelefono);

		JLabel lblNewLabel = new JLabel("Cedula");
		lblNewLabel.setBounds(59, 80, 46, 14);
		contentPane.add(lblNewLabel);

		lblNombre = new JLabel("Nombre");
		lblNombre.setBounds(205, 80, 46, 14);
		contentPane.add(lblNombre);

		lblApellido = new JLabel("Apellido");
		lblApellido.setBounds(60, 147, 46, 14);
		contentPane.add(lblApellido);

		lblFechaNacimiento = new JLabel("Fecha Nacimiento");
		lblFechaNacimiento.setBounds(205, 147, 86, 14);
		contentPane.add(lblFechaNacimiento);

		lblTelefono = new JLabel("Telefono");
		lblTelefono.setBounds(60, 216, 46, 14);
		contentPane.add(lblTelefono);

		lblNombre_4 = new JLabel("Correo");
		lblNombre_4.setBounds(205, 216, 46, 14);
		contentPane.add(lblNombre_4);

		txtCorreo = new JTextField();
		txtCorreo.setColumns(10);
		txtCorreo.setAlignmentX(200.2f);
		txtCorreo.setBounds(205, 241, 86, 20);
		contentPane.add(txtCorreo);

		txtDireccion = new JTextField();
		txtDireccion.setColumns(10);
		txtDireccion.setAlignmentX(200.2f);
		txtDireccion.setBounds(135, 318, 86, 20);
		contentPane.add(txtDireccion);

		lblNombre_1 = new JLabel("Direccion");
		lblNombre_1.setBounds(135, 293, 46, 14);
		contentPane.add(lblNombre_1);

		JButton btnGuardar = new JButton("Crear");
		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					controlador = new PacienteControlador();

					String cedula = txtCedula.getText();
					String nombre = txtNombre.getText();
					String apellido = txtApellido.getText();
					Date fecha_nacimiento = Date.valueOf(txtFechaNacimiento.getText());
					String telefono = txtTelefono.getText();
					String correo = txtCorreo.getText();
					String direccion = txtDireccion.getText();

					if (cedula.isBlank() || nombre.isBlank() || apellido.isBlank()) {
						JOptionPane.showMessageDialog(null, "DEBE LLENAR LOS DATOS OBLIGATORIOS PARA CREAR PACIENTE");
						return;
					}

					Paciente paciente = new Paciente(0, cedula, nombre, apellido, fecha_nacimiento, telefono, correo,
							direccion);
					boolean respuesta = controlador.crearpaciente(paciente);

					if (respuesta) {
						JOptionPane.showMessageDialog(null, "USUARIO CREADO");
					} else {
						JOptionPane.showMessageDialog(null, "USUARIO NO CREADO");

					}
					
					txtCedula.setText("");
					txtNombre.setText("");
					txtApellido.setText("");
					txtFechaNacimiento.setText("");
					txtTelefono.setText("");
					txtCorreo.setText("");
					txtDireccion.setText("");

				} catch (IllegalArgumentException e2) {
					JOptionPane.showMessageDialog(null, "La fecha debe estar en formato AAAA-MM-DD");
				}

			}
		});
		btnGuardar.setBounds(132, 375, 89, 23);
		contentPane.add(btnGuardar);
		
		table = new JTable();
		table.setBounds(313, 57, 488, 327);
		contentPane.add(table);
		
		JButton btnmostrar = new JButton("Mostrar");
		btnmostrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			
				cargartabla();

		
			}
		});
		btnmostrar.setBounds(392, 447, 89, 23);
		contentPane.add(btnmostrar);
		
	

	}
	
	public void cargartabla() {
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"ID", "CEDULA", "NOMBRE", "APELLIDO", "FECHA NACIMIENTO","TELEFONO","CORREO","DIRRECION"}, 0);
		controlador = new PacienteControlador();

		modelo.setRowCount(0);
		List<Paciente> lista = controlador.listar();
		
		for (Paciente p : lista) {
			modelo.addRow(new Object[] {p.getCedula(),p.getNombre(),p.getApellido(),p.getFechaNacimiento(),p.getTelefono(),p.getCorreo()});
		}
		table.setModel(modelo);

	}
}
