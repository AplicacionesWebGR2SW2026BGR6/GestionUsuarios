package clases;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;

public class Persona implements Serializable{

	private static final long serialVersionUID = 1L;
	
	private Integer id;
	private String cedula;
	private String nombre;
	private String apellido;
	
	
	public Persona() {
		super();
	}
	
	public Persona(String cedula, String nombre, String apellido) {
	    super();
	    this.cedula = cedula;
	    this.nombre = nombre;
	    this.apellido = apellido;
	}
	
	public Persona(Integer id, String cedula, String nombre, String apellido) {
		super();
		this.id = id;
		this.cedula = cedula;
		this.nombre = nombre;
		this.apellido = apellido;
	}
	
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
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

	@Override
	public String toString() {
		return "Persona [cedula=" + cedula + ", nombre=" + nombre + ", apellido=" + apellido + "]";
	}
	
	//Operaciones CRUD sobre persona
	
	//Eliana
	
	public static List<Persona> Listar(){
//		if (personas == null || personas.isEmpty()) {
//			personas = new ArrayList<>();
//			personas.add(new Persona(1, "1234567890", "Juan", "Perez"));
//			personas.add(new Persona(2, "0987654321", "Maria", "Gonzalez"));
//			personas.add(new Persona(3, "1122334455", "Pedro", "Ramirez"));
//		}
		return new ArrayList<>();
	}
	
	public static Persona getById(Integer id) {
//		for (Persona persona : Listar()) {
//			if (persona.getId() == id) {
//				return persona;
//			}
//		}
//		
		return null;
	}
	
	public static void update(Persona persona) {
//		 for (int i = 0; i < Listar().size(); i++) {
//			 Persona actual = Listar().get(i);
//			 
//			 if(actual.getId() == persona.getId()) {
//				 Listar().set(i, persona);
//				 break;
//			 }
//		 }
	}

	public static void crear(Persona persona) {

	    String sql = "INSERT INTO persona (cedula, nombre, apellido) VALUES (?, ?, ?)";

	    try (Connection conexion = Conexion.getConexion();
	         PreparedStatement ps = conexion.prepareStatement(sql)) {

	        ps.setString(1, persona.getCedula());
	        ps.setString(2, persona.getNombre());
	        ps.setString(3, persona.getApellido());

	        ps.executeUpdate();

	    } catch (SQLException e) {
	        System.err.println("Error al crear persona: " + e.getMessage());
	    }
	}

	public static void eliminar(Integer id) {

	    String sql = "DELETE FROM persona WHERE id = ?";

	    try (Connection conexion = Conexion.getConexion();
	         PreparedStatement ps = conexion.prepareStatement(sql)) {

	        ps.setInt(1, id);

	        ps.executeUpdate();

	    } catch (SQLException e) {
	        System.err.println("Error al eliminar persona: " + e.getMessage());
	    }
	}
	
}
