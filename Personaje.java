public class Personaje {
    private String nombre;  
    private int edad;

    public Personaje(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
    public String getNombre() {
        return nombre;
    }
    public int getEdad() {
        return edad;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setEdad(int edad) {
        if (edad > 0) {
            this.edad = edad;
        }
    }
    public void accion() {
        System.out.println(nombre + "realiza una acción misteriosa");
    }
}
