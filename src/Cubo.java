public class Cubo {

    private int capacidad;
    private int contenido;

    public Cubo(int capacidad, int contenido) {

        if (contenido > capacidad) {
            contenido = capacidad;
        }

        this.contenido = contenido;
        this.capacidad = capacidad;
    }

    public void setContenido(int contenido) {
        this.contenido = contenido;
    }

    public int getContenido() {
        return this.contenido;
    }

    public int getCapacidad() {
        return this.capacidad;
    }
}
