public class Guerrero extends Personaje {
    public Guerrero(String nombre, int edad) {
        super(nombre, edad);
    }
    @Override
    public void accion() {
        System.out.println(getNombre() + " tiene un buen espiritu de lucha y gran fuerza ");
    }
}
