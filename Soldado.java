// CLASE BASE SOLDADO
// ATRIBUTOS Y METODOS COMUNES A TODOS LOS TIPOS DE SOLDADOS
package laboratorio09_dsoo;

public class Soldado {
    protected String nombre;   
    protected int vida;        
    protected int ataque;      
    protected int defensa;     
    protected int fila;        
    protected int columna;    

    // CONSTRUCTOR
    public Soldado(String nombre, int vida, int ataque, int defensa, int fila, int columna) {
        this.nombre = nombre;
        this.vida = vida;
        this.ataque = ataque;
        this.defensa = defensa;
        this.fila = fila;
        this.columna = columna;
    }

    // OBTIENE LA VIDA ACTUAL
    public int getVida() {
        return vida;
    }

    // OBTIENE EL NOMBRE
    public String getNombre() {
        return nombre;
    }

    // DATOS BASICOS DEL SOLDADO
    public String mostrarDatos() {
        return nombre + " [Vida=" + vida + ", Atk=" + ataque + ", Def=" + defensa + ", Pos=(" + fila + "," + columna + ")]";
    }

    // PERMITE MODIFICAR LA POSICION
    public void setPosicion(int f, int c) {
        this.fila = f;
        this.columna = c;
    }
}
