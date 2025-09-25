public class Explorador extends Personaje {
    public Explorador(String nombre, int edad) {
        super(nombre, edad);
    }
    @Override
    public void accion() {
        System.out.println(getNombre() + " se mueve de una manera muy sigilosa entre el campo ");
    }
}
