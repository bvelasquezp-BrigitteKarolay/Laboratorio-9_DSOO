// CLASE LANCERO
// HEREDA DE SOLDADO Y AGREGA LONGITUD DE LANZA Y ACCION SCHILTROM

package laboratorio09_dsoo;

public class Lancero extends Soldado {
    private int longitudLanza;

    // CONSTRUCTOR
    public Lancero(String nombre, int vida, int fila, int columna, int longitudLanza) {
        super(nombre, vida, 5, 10, fila, columna);
        this.longitudLanza = longitudLanza;
    }

    // SCHILTROM: ACCION DEFENSIVA QUE AUMENTA LA DEFENSA
    public void schiltrom() {
        defensa += 1;
    }

    // DATOS INCLUYENDO LONGITUD DE lanza
    @Override
    public String mostrarDatos() {
        return "LANCERO " + super.mostrarDatos() + " [LongL=" + longitudLanza + "]";
    }
}
