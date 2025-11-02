// CLASE ESPADACHIN
// HEREDA DE SOLDADO Y AGREGA LONGITUD DE ESPADA Y ACCION ESPECIAL
package laboratorio09_dsoo;

public class Espadachin extends Soldado {
    private int longitudEspada;

    // CONSTRUCTO
    public Espadachin(String nombre, int vida, int fila, int columna, int longitudEspada) {
        super(nombre, vida, 10, 8, fila, columna);
        this.longitudEspada = longitudEspada;
    }

    // AUMENTA DEFENSA AL CREAR MURO DE ESCUDOS
    public void muroDeEscudos() {
        defensa += 1;
    }

    // MUESTRA DATOS
    @Override
    public String mostrarDatos() {
        return "ESPADACHIN " + super.mostrarDatos() + " [LongEsp=" + longitudEspada + "]";
    }
}
