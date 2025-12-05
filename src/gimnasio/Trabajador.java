package gimnasio;

public class Trabajador extends Persona{

private String usuario;
private String contraseña;
private String cargo;

public Trabajador(String dni, String nombre, String usuario, String contraseña, String cargo){
	 super(dni, nombre);
	this.usuario=usuario;
	this.contraseña=contraseña;
	this.cargo=cargo;
	
	
}    
@Override
public void visualizar() {
    System.out.println("TRABAJADOR");
    System.out.println("DNI: " + dni);
    System.out.println("Nombre: " + nombre);
    System.out.println("Usuario: " + usuario);
    System.out.println("Cargo: " + cargo);
}
}

