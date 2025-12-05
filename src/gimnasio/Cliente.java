package gimnasio;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

public class Cliente extends Persona {
    private LocalDate fechaAlta;
    private Map<String, Entrenamiento> entrenamientos = new LinkedHashMap<>();
    private int contador = 100;

    public Cliente(String dni, String nombre, LocalDate fechaAlta) {
        super(dni, nombre);
        this.fechaAlta = fechaAlta;
    }

    public void addEntrenamiento(LocalDate fecha, String ejercicio, int repeticiones) {
        String codigo = "WOD-" + contador++;
        entrenamientos.put(codigo, new Entrenamiento(fecha, ejercicio, repeticiones));
    }

    public Map<String, Entrenamiento> getEntrenamientos() {
        return entrenamientos;
    }

    @Override
    public void visualizar() {
        System.out.println(" CLIENTE");
        System.out.println("DNI: " + dni);
        System.out.println("Nombre: " + nombre);
        System.out.println("Fecha Alta: " + fechaAlta);
        System.out.println("Entrenamientos:");
        entrenamientos.forEach((k, v) -> System.out.println(k + ": " + v));
    }
}
