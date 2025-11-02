// CLASE EJERCITO
// MANEJA LA COLECCION DE SOLDADOS Y METODOS ESTADISTICOS

package laboratorio09_dsoo;
import java.util.*;


public class Ejercito {
    private String reino;           
    private List<Soldado> soldados; 

    // CONSTRUCTOR
    public Ejercito(String reino, boolean usarArrayList) {
        this.reino = reino;
        this.soldados = new ArrayList<>(); 
    }

    // AGREGA UN SOLDADO AL EJERCITO
    public void agregarSoldado(Soldado s) {
        soldados.add(s);
    }

    // RETORNA EL SOLDADO CON MAS VIDA (ASUME AL MENOS UNO)
    public Soldado soldadoMasVida() {
        if (soldados.isEmpty()) return null;
        Soldado max = soldados.get(0);
        for (Soldado s : soldados) {
            if (s.getVida() > max.getVida()) max = s;
        }
        return max;
    }

    // CALCULA PROMEDIO DE VIDA
    public double promedioVida() {
        if (soldados.isEmpty()) return 0;
        double suma = 0;
        for (Soldado s : soldados) suma += s.getVida();
        return suma / soldados.size();
    }

    // SUMA TOTAL DE VIDA DEL EJERCITO
    public int vidaTotal() {
        int suma = 0;
        for (Soldado s : soldados) suma += s.getVida();
        return suma;
    }

    // ORDENA LA LISTA POR VIDA DESCENDENTE (SORT)
    public void ordenarPorVida() {
        for (int i = 0; i < soldados.size() - 1; i++) {
            int idxMax = i;
            for (int j = i + 1; j < soldados.size(); j++) {
                if (soldados.get(j).getVida() > soldados.get(idxMax).getVida()) {
                    idxMax = j;
                }
            }
            Collections.swap(soldados, i, idxMax);
        }
    }

    // MUESTRA TODOS LOS SOLDADOS EN ORDEN DE CREACION 
    public void mostrarEjercito() {
        for (Soldado s : soldados) {
            System.out.println("  " + s.mostrarDatos());
        }
    }

    public String getReino() {
        return reino;
    }

    public List<Soldado> getSoldados() {
        return soldados;
    }
}
