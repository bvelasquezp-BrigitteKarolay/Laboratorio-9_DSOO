// CLASE ARQUERO
// HEREDA DE SOLDADO Y AGREGA FLECHAS Y METODO DISPARAR
package laboratorio09_dsoo;

public class Arquero extends Soldado {
    private int flechas;

    // CONSTRUCTOR
    public Arquero(String nombre, int vida, int fila, int columna, int flechas) {
        super(nombre, vida, 7, 3, fila, columna);
        this.flechas = flechas;
    }

    // METODO DISPARAR: CONSUME UNA FLECHA SI HAY
    public void disparar() {
        if (flechas > 0) flechas--;
    }

    // MUESTRA DATOS INCLUYENDO FLECHAS RESTANTES
    @Override
    public String mostrarDatos() {
        return "ARQUERO " + super.mostrarDatos() + " [Flechas=" + flechas + "]";
    }
}
