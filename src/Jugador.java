import java.util.Random;
import javax.swing.JPanel;

public class Jugador {

    private final int TOTAL_CARTAS = 10;
    private final int MARGEN_IZQUIERDA = 10;
    private final int DISTANCIA_ENTRE_CARTAS = 50;
    private final int MARGEN_SUPERIOR = 10;

    private Random r = new Random();
    private Carta[] cartas = new Carta[TOTAL_CARTAS];

    public void repartir() {
        for (int i = 0; i < TOTAL_CARTAS; i++) {
            cartas[i] = new Carta(r);
        }
    }

    public void mostrar(JPanel pnl) {
        pnl.removeAll();
        pnl.setLayout(null);
        int posicion = MARGEN_IZQUIERDA + DISTANCIA_ENTRE_CARTAS * (TOTAL_CARTAS - 1);
        for (Carta andrea : cartas) {
            andrea.mostrar(posicion, MARGEN_SUPERIOR, pnl);
            posicion -= DISTANCIA_ENTRE_CARTAS;
        }
        pnl.repaint();
    }

    public String getGrupos() {
        String resultado = "No se encontraron grupos";

        int[] contadores = new int[NombreCarta.values().length];
        for (Carta carta : cartas) {
            contadores[carta.getNombre().ordinal()]++;
        }
        boolean hayGrupos = false;
        for (int i = 0; i < contadores.length; i++) {
            if (contadores[i] >= 2) {
                hayGrupos = true;
                break;
            }
        }
        if (hayGrupos) {
            resultado = "Se encontraron los siguientes grupos:\n";
            int indice = 0;
            for (int contador : contadores) {
                if (contador >= 2) {
                    resultado += Grupo.values()[contador].toString() + " de " + NombreCarta.values()[indice].toString()
                            + "\n";
                }
                indice++;
            }
        }
        return resultado;
    }


    public String getEscaleras() {
        String resultado = "No se encontraron escaleras";

        for (Pinta pinta : Pinta.values()) {
            int[] contPinta = new int[NombreCarta.values().length];
            for (Carta carta : cartas) {
                if (carta.getPinta() == pinta) {
                    contPinta[carta.getNombre().ordinal()]++;
                }
            }

            int inicio = 0;
            int longitud = 0;
            for (int i = 0; i < contPinta.length; i++) {
                if (contPinta[i] >= 1) {
                    if (longitud == 0) inicio = i;
                    longitud++;
                }
                if (contPinta[i] == 0 || i == contPinta.length - 1) {
                    if (longitud >= 2) {
                        if (resultado.equals("No se encontraron escaleras")) {
                            resultado = "Se encontraron las siguientes escaleras:\n";
                        }
                        resultado += Grupo.values()[longitud].toString()
                                + " de " + pinta.toString()
                                + ": " + NombreCarta.values()[inicio].toString()
                                + " al " + NombreCarta.values()[inicio + longitud - 1].toString()
                                + "\n";
                    }
                    longitud = 0;
                }
            }
        }
        return resultado;
    }

    
    public int getPuntaje() {
        int puntaje = 0;

        int[] contadores = new int[NombreCarta.values().length];
        for (Carta carta : cartas) {
            contadores[carta.getNombre().ordinal()]++;
        }

        int[] escTrebol   = new int[NombreCarta.values().length];

        int[] escPica     = new int[NombreCarta.values().length];

        int[] escCorazon  = new int[NombreCarta.values().length];

        int[] escDiamante = new int[NombreCarta.values().length];

        for (Pinta pinta : Pinta.values()) {
            int[] contPinta = new int[NombreCarta.values().length];
            for (Carta carta : cartas) {
                if (carta.getPinta() == pinta) {
                    contPinta[carta.getNombre().ordinal()]++;
                }
            }
            int inicio = 0;
            int longitud = 0;
            for (int i = 0; i < contPinta.length; i++) {
                if (contPinta[i] >= 1) {
                    if (longitud == 0) inicio = i;
                    longitud++;
                }
                if (contPinta[i] == 0 || i == contPinta.length - 1) {
                    if (longitud >= 2) {
                        for (int k = inicio; k < inicio + longitud; k++) {
                            if (pinta == Pinta.TREBOL)   escTrebol[k]   = 1;
                            if (pinta == Pinta.PICA)     escPica[k]     = 1;
                            if (pinta == Pinta.CORAZON)  escCorazon[k]  = 1;
                            if (pinta == Pinta.DIAMANTE) escDiamante[k] = 1;
                        }
                    }
                    longitud = 0;
                }
            }
        }

        for (Carta carta : cartas) {
            int v = carta.getNombre().ordinal();
            int enFigura = 0;

            if (contadores[v] >= 2)     
                                                   enFigura = 1;
            if (carta.getPinta() == Pinta.TREBOL   && escTrebol[v]   == 1) enFigura = 1;

            if (carta.getPinta() == Pinta.PICA     && escPica[v]     == 1) enFigura = 1;

            if (carta.getPinta() == Pinta.CORAZON  && escCorazon[v]  == 1) enFigura = 1;

            if (carta.getPinta() == Pinta.DIAMANTE && escDiamante[v] == 1) enFigura = 1;

            if (enFigura == 0) {

                puntaje += carta.getValor(); 
            }
        }
        return puntaje;
    }
}