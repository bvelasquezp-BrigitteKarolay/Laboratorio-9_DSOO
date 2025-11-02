// CLASE MAPA
// TABLERO 5X5, EJERCITOS, SOLDADOS SIN SOLAPAR, BONUS

package laboratorio09_dsoo;
import java.util.*;

public class Mapa {
    private String territorio;        
    private String[][] tablero;       
    private Ejercito e1, e2;          
    private Random random = new Random();

    // CONSTRUCTOR
    public Mapa(String territorio) {
        this.territorio = territorio;
        this.tablero = new String[5][5];
    }

    // DOS EJERCITOS
    public void generar() {
        String[] reinos = {"Inglaterra", "Francia", "Castilla-Aragon", "Moros", "Sacro Imperio Romano-Germanico"};
        e1 = new Ejercito(reinos[random.nextInt(reinos.length)], false);
        do {
            e2 = new Ejercito(reinos[random.nextInt(reinos.length)], true);
        } while (e1.getReino().equals(e2.getReino())); 

        int cant1 = random.nextInt(10) + 1;
        int cant2 = random.nextInt(10) + 1;

        llenarEjercito(e1, cant1, 1);
        llenarEjercito(e2, cant2, 2);

        aplicarBonusTerritorio(); // APLICA BONUS SSOLO SI CORRESPONDE
    }

    // CREA Y COLOCA CANT SOLDADOS EN EJERCITO E, SIN SOLAPAR
    private void llenarEjercito(Ejercito e, int cant, int num) {
        for (int i = 0; i < cant; i++) {
            int fila, col;
            // BUSCA UNA CELDA LIBRE
            do {
                fila = random.nextInt(5);
                col = random.nextInt(5);
            } while (tablero[fila][col] != null);

            // CREA TIPO ALEATORIO: 0=esp,1=arqu,2=cab,3=lanc
            int tipo = random.nextInt(4);
            Soldado s;
            switch (tipo) {
                case 0:
                    s = new Espadachin("Espadachin" + (i+1) + "X" + num, random.nextInt(3) + 8, fila, col, random.nextInt(3) + 1);
                    break;
                case 1:
                    s = new Arquero("Arquero" + (i+1) + "X" + num, random.nextInt(3) + 3, fila, col, random.nextInt(5) + 1);
                    break;
                case 2:
                    s = new Caballero("Caballero" + (i+1) + "X" + num, random.nextInt(3) + 10, fila, col, random.nextBoolean(), "espada");
                    break;
                default:
                    s = new Lancero("Lancero" + (i+1) + "X" + num, random.nextInt(4) + 5, fila, col, random.nextInt(3) + 1);
                    break;
            }

            tablero[fila][col] = s.getNombre(); 
            e.agregarSoldado(s);               
        }
    }

    // APLICA BONUS DE TERRITORIO
    private void aplicarBonusTerritorio() {
        // MAPA DE REINOS A TERRITORIOS FAVORABLES
        Map<String, List<String>> bonus = new HashMap<>();
        bonus.put("Inglaterra", Arrays.asList("bosque"));
        bonus.put("Francia", Arrays.asList("campo abierto"));
        bonus.put("Castilla-Aragon", Arrays.asList("montana"));
        bonus.put("Moros", Arrays.asList("desierto"));
        bonus.put("Sacro Imperio Romano-Germanico", Arrays.asList("bosque","playa","campo abierto"));

        // APLICAR A EJERCITO 1
        if (bonus.containsKey(e1.getReino())) {
            if (bonus.get(e1.getReino()).contains(territorio)) {
                for (Soldado s : e1.getSoldados()) s.vida += 1;
            }
        }
        // APLICAR A EJERCITO 2
        if (bonus.containsKey(e2.getReino())) {
            if (bonus.get(e2.getReino()).contains(territorio)) {
                for (Soldado s : e2.getSoldados()) s.vida += 1;
            }
        }
    }

    // TABLERO POR PANTALLA
    public void mostrarMapa() {
        System.out.println("INICIO DEL LAB 9 - TOPOGRAFIA Y REINOS");
        System.out.println("TABLERO (TERRITORIO: " + territorio + ")\n");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                String cel = tablero[i][j] == null ? "__" : tablero[i][j];
                System.out.print("|" + cel + "\t");
            }
            System.out.println("|");
        }
        System.out.println();
    }

    // RESUMEN FINAL: ORDENA, CALCULA PROBABILIDADES Y DECIDE UN GANADOR ALEATORIO
    public void resumenBatalla() {
        e1.ordenarPorVida();
        e2.ordenarPorVida();

        double total1 = e1.vidaTotal();
                double total2 = e2.vidaTotal();

        double p1 = (total1 + total2 == 0) ? 50.0 : (total1 * 100.0) / (total1 + total2);
        double p2 = 100.0 - p1;

        double aleatorio = random.nextDouble() * 100.0;
        String ganador = aleatorio <= p1 ? e1.getReino() : e2.getReino();

        System.out.println("Probabilidades de victoria segun suma de niveles de vida:");
        System.out.printf("%s: %.0f  %.2f%%\n", e1.getReino(), total1, p1);
        System.out.printf("%s: %.0f  %.2f%%\n", e2.getReino(), total2, p2);
        System.out.printf("\nAleatorio generado: %.2f -> EL GANADOR ES: %s\n", aleatorio, ganador);
    }
    public Ejercito getEj1() { return e1; }
        public Ejercito getEj2() { return e2; }
}

