//AUTORA: VELASQUEZ PUMA BRIGITTE KAROLAY
// CLASE MAIN
package laboratorio09_dsoo;

// EJECUTA LA GENERACION DEL MAPA, MUESTRA DATOS Y RESUMEN
public class Laboratorio09_DSOO {
    public static void main(String[] args) {
        // NMAPA CON UN TIPO DE TERRENO
        Mapa mapa = new Mapa("montana");

        // EJERCITOS Y POSICIONES ALEATORIAS
        mapa.generar();

        // MOSTRAR TABLERO
        mapa.mostrarMapa();

        // OBTENER EJERCITOS
        Ejercito e1 = mapa.getEj1();
        Ejercito e2 = mapa.getEj2();

        // DATOS EJERCITO 1
                System.out.println("DATOS EJERCITO 1: " + e1.getReino());
        e1.mostrarEjercito();
        System.out.println("SOLDADO CON MAS VIDA: " + (e1.soldadoMasVida() != null ? e1.soldadoMasVida().mostrarDatos() : "Ninguno"));
        System.out.println("PROMEDIO NIVEL DE VIDA: " + String.format("%.2f", e1.promedioVida()));

        // DATOS EJERCITO 2
        System.out.println("\nDATOS EJERCITO 2: " + e2.getReino());
        e2.mostrarEjercito();
        System.out.println("SOLDADO CON MAS VIDA: " + (e2.soldadoMasVida() != null ? e2.soldadoMasVida().mostrarDatos() : "Ninguno"));
        System.out.println("PROMEDIO NIVEL DE VIDA: " + String.format("%.2f", e2.promedioVida()));
        System.out.println();

        // RESUMEN Y GANADOR
        mapa.resumenBatalla();

        // FIN
        System.out.println("\nFIN DEL PROGRMA.");
    }
}



