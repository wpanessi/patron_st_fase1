package juego.afterpattern;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class JuegoP {

    private static final String[] PLANTILLA = {
            "#########",
            "#S..#...#",
            "#.#.#.#.#",
            "#.#...#.#",
            "#.#####.#",
            "#......X#",
            "#########"
    };

    private ModoJuego modo = new ModoMenu();
    private final Random rnd = new Random();
    private final Scanner sc = new Scanner(System.in);

    private char[][] mapa;
    private boolean[][] hayEsqueleto;
    private int jugFila, jugCol;
    private int vida;
    private int pociones;
    private int esqueletosRestantes;

    public void jugar() {
        while (true) {
            modo.mostrar(this);
            System.out.print("> ");
            modo.procesar(this, sc.nextLine().trim());
        }
    }

    public void setModo(ModoJuego m) { this.modo = m; }
    public Random getRnd() { return rnd; }

    public int getVida() { return vida; }
    public void setVida(int v) { this.vida = v; }
    public int getPociones() { return pociones; }
    public void setPociones(int p) { this.pociones = p; }
    public int getEsqueletosRestantes() { return esqueletosRestantes; }

    public char celda(int f, int c) { return mapa[f][c]; }
    public boolean hayEsqueletoEn(int f, int c) { return hayEsqueleto[f][c]; }
    public int getJugFila() { return jugFila; }
    public int getJugCol() { return jugCol; }
    public void moverJugador(int f, int c) { jugFila = f; jugCol = c; }

    public void quitarEsqueleto(int f, int c) {
        hayEsqueleto[f][c] = false;
        esqueletosRestantes--;
    }

    public void iniciarPartida(int n) {
        int filas = PLANTILLA.length;
        int cols = PLANTILLA[0].length();
        mapa = new char[filas][cols];
        hayEsqueleto = new boolean[filas][cols];
        List<int[]> libres = new ArrayList<>();
        for (int r = 0; r < filas; r++) {
            for (int c = 0; c < cols; c++) {
                char ch = PLANTILLA[r].charAt(c);
                if (ch == 'S') {
                    jugFila = r; jugCol = c; mapa[r][c] = '.';
                } else if (ch == 'X') {
                    mapa[r][c] = 'X';
                } else {
                    mapa[r][c] = ch;
                    if (ch == '.') libres.add(new int[]{r, c});
                }
            }
        }
        Collections.shuffle(libres, rnd);
        int total = Math.min(n, libres.size());
        for (int i = 0; i < total; i++) {
            int[] celda = libres.get(i);
            hayEsqueleto[celda[0]][celda[1]] = true;
        }
        esqueletosRestantes = total;
        vida = 100;
        pociones = 2;
    }

    public void dibujarMapa() {
        for (int r = 0; r < mapa.length; r++) {
            StringBuilder sb = new StringBuilder();
            for (int c = 0; c < mapa[0].length; c++) {
                if (r == jugFila && c == jugCol) sb.append('@');
                else if (hayEsqueleto[r][c]) sb.append('E');
                else sb.append(mapa[r][c]);
            }
            System.out.println(sb);
        }
    }

    public void salir() {
        System.out.println("Hasta la proxima.");
        System.exit(0);
    }

}
