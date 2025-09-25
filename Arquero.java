public class Arquero extends Personaje {
    public Arquero(String nombre, int edad) {
        super(nombre, edad);
    }
    @Override
    public void accion() {
        System.out.println(getNombre() + " Dispara flechas con una increible presicion ");
    }
}

