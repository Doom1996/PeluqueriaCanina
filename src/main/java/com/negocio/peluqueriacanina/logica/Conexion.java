package com.negocio.peluqueriacanina.logica;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
	private static final String Controlador = "com.mysql.cj.jdbc.Driver";
	private static final String URL = "jdbc:mysql://localhost:3306/peluqueria_canina";
	private static final String USR = "root";
	private static final String PASSWORD = "0303456A";

	static {// punto estatico o analisis para ver si es correcto

		try {
			Class.forName(Controlador);//se utiliza para cargar dinámicamente una clase en tiempo de ejecución, obteniendo una referencia a su objeto Class.Se usa principalmente en escenarios como la reflexión, inyección de dependencias, plugins.
			System.out.println("!Controlador cargado correctamente!");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
			System.out.println("!Controlador no cargado!");
		}
	}

	public Connection conectar() {

		Connection conexion = null;

		try {
			conexion = DriverManager.getConnection(URL, USR, PASSWORD);
			System.out.println("Conexion cargada!!");
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("Conexion no cargada!!");//Si el usuario, contraseña, host o puerto están mal → lanza SQLException.
		}
		return conexion;
	}

	public static void main(String[] args) {
	
		Conexion c = new Conexion();
		c.conectar();
		
	}
}