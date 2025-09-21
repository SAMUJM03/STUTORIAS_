abstract class Persona {
    protected String nombre;
    protected String correo;

    public Persona(String nombre, String correo) {
        this.nombre = nombre;
        this.correo = correo;
    }

    public abstract void mostrarRol();

    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }
}

class Estudiante extends Persona implements Calificable {
    private final String carrera;

    public Estudiante(String nombre, String correo, String carrera) {
        super(nombre, correo);
        this.carrera = carrera;
    }

    @Override
    public void mostrarRol() {
        System.out.println("Soy un estudiante de CESDE de la carrera: " + carrera);
    }

    @Override
    public void calificar(double nota) {
        System.out.println("El estudiante recibió una calificación de: " + nota);
    }
}

class Tutor extends Persona implements Calificable {
    private final String especialidad;

    public Tutor(String nombre, String correo, String especialidad) {
        super(nombre, correo);
        this.especialidad = especialidad;
    }

    @Override
    public void mostrarRol() {
        System.out.println("Soy un tutor especializado en: " + especialidad);
    }

    @Override
    public void calificar(double nota) {
        System.out.println("El tutor fue evaluado con una calificación de: " + nota);
    }
}

interface Calificable {
    void calificar(double nota);
}

public class ModelosPOO {
    public static void main(String[] args) {
        Persona[] personas = new Persona[2];
        personas[0] = new Estudiante("Juan Pérez", "juan@cesde.edu", "Programación");
        personas[1] = new Tutor("Ana Torres", "ana@cesde.edu", "Matemáticas");

        for (Persona p : personas) {
            p.mostrarRol();
        }

        Calificable estudiante = new Estudiante("Carlos Gómez", "carlos@cesde.edu", "Diseño");
        estudiante.calificar(4.5);

        Calificable tutor = new Tutor("Luis Fernández", "luis@cesde.edu", "Inglés");
        tutor.calificar(5.0);
    }
}
