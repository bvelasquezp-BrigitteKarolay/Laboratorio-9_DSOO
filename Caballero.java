// CLASE CABALLERO
// HEREDA DE SOLDADO Y MANEJA ESTADO MONTADO/DESMONTADO Y ENFASIS EN ENVESTIR
package laboratorio09_dsoo;

public class Caballero extends Soldado {
    private boolean montado; 
    private String arma;  

    // CONSTRUCTOR
    public Caballero(String nombre, int vida, int fila, int columna, boolean montado, String arma) {
        super(nombre, vida, 13, 7, fila, columna);
        this.montado = montado;
        this.arma = arma;
    }

    // MONTAR: CAMBIA ESTADO Y ARMA A LANZA
    public void montar() {
        montado = true;
        arma = "lanza";
    }

    // DESMONTAR: CAMBIA ESTADO Y ARMA A ESPADA
    public void desmontar() {
        montado = false;
        arma = "espada";
    }

    // ENVESTIR: DEVUELVE EL VALOR DE ATAQUE SEGUN ESTADO 
    public int envestir() {
        return montado ? ataque * 3 : ataque * 2;
    }

    // MUESTRA DATOS INCLUYENDO ESTADO DE MONTURA Y ARMA
    @Override
    public String mostrarDatos() {
        return "CABALLERO " + super.mostrarDatos() + " [Montado=" + montado + ", Arma=" + arma + "]";
    }
}
