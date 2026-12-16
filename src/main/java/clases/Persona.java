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
	
	public static List<Persona> Listar(){
		List<Persona> personas = new ArrayList<>();
		String sql = "SELECT id, cedula, nombre, apellido FROM persona ORDER BY id ASC";

		try (Connection con = Conexion.getConexion();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				personas.add(new Persona(rs.getInt("id"), rs.getString("cedula"),
						rs.getString("nombre"), rs.getString("apellido")));
			}
		} catch (SQLException e) {
			System.out.println("Error al listar personas: " + e.getMessage());
			return new ArrayList<>();
		}
		return personas;
	}
	
	public static Persona getById(Integer id) {
		String sql = "SELECT id, cedula, nombre, apellido FROM persona WHERE id = ?";

		try (Connection con = Conexion.getConexion();
				PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					return new Persona(rs.getInt("id"), rs.getString("cedula"),
							rs.getString("nombre"), rs.getString("apellido"));
				}
			}
		} catch (SQLException e) {
			System.out.println("Error al obtener persona: " + e.getMessage());
		}
		return null;
	}
	
	public static void update(Persona persona) {
		String sql = "UPDATE persona SET cedula = ?, nombre = ?, apellido = ? WHERE id = ?";

		try (Connection con = Conexion.getConexion();
				PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, persona.getCedula());
			ps.setString(2, persona.getNombre());
			ps.setString(3, persona.getApellido());
			ps.setInt(4, persona.getId());
			ps.executeUpdate();
		} catch (SQLException e) {
			System.out.println("Error al actualizar persona: " + e.getMessage());
		}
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

	public static boolean datosValidos(String cedula, String nombre, String apellido) {
		return cedula != null && cedula.matches("\\d{10}")
				&& nombre != null && !nombre.isBlank() && nombre.length() <= 100
				&& apellido != null && !apellido.isBlank() && apellido.length() <= 100;
	}
	
}
