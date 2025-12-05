package main;

import java.time.LocalDate;
import java.util.Iterator;
import java.util.Map;

import gimnasio.Cliente;
import gimnasio.Entrenamiento;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		 Cliente c = new Cliente("12345678A", "Will", LocalDate.now());

	        c.addEntrenamiento(LocalDate.of(2024, 1, 10), "Sentadillas", 30);
	        c.addEntrenamiento(LocalDate.of(2024, 1, 11), "Flexiones", 20);
	        c.addEntrenamiento(LocalDate.of(2024, 1, 12), "Burpees", 15);
	        {
	        	
	            System.out.println("Cliente");
	            c.visualizar();

	          
	            Iterator<Map.Entry<String, Entrenamiento>> it = c.getEntrenamientos().entrySet().iterator();

	            while (it.hasNext()) {
	                Map.Entry<String, Entrenamiento> entry = it.next();
	                Entrenamiento e = entry.getValue();
	                e.setFecha(e.getFecha().plusDays(9));
	            }

	            System.out.println("Cliente modificado");
	            c.visualizar();
	        }
	    }
	        	
	        	
	        	
	        	
	        	
	        	
	        }

